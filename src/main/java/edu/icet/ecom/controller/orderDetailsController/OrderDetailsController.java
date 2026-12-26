package edu.icet.ecom.controller.orderDetailsController;

import edu.icet.ecom.db.DBConnection;
import edu.icet.ecom.model.Item;
import edu.icet.ecom.model.OrderItemDetail;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderDetailsController implements OrderDetailsService{
    ObservableList<String> itemIdList= FXCollections.observableArrayList();
    ObservableList<OrderItemDetail> orderDetailList=FXCollections.observableArrayList();

    @Override
    public ObservableList<String> loadItemids() {
        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("select * from item");
            ResultSet resultSet = statement.executeQuery();
            while(resultSet.next()){
                itemIdList.add(resultSet.getString(1));

            }

            return itemIdList;
        } catch (SQLException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("SQL Error");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
        return null;
    }

    @Override
    public Item setItems(String itemCode) {
        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("select * from item where ItemCode=?");
            statement.setObject(1,itemCode);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()){
                Item item=new Item(
                        resultSet.getString("itemCode"),
                        resultSet.getString("Description"),
                        resultSet.getString("PackSize"),
                        resultSet.getDouble("UnitPrice"),
                        resultSet.getInt("QtyOnHand")

                );

                return item;
            }
        } catch (SQLException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("SQL Error");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
        return null;
    }

    @Override
    public ObservableList<OrderItemDetail> getOrderDetails(String id) {
        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("select i.ItemCode,i.Description,i.UnitPrice,od.OrderQTY,od.Discount from item i inner join orderdetail od on i.ItemCode = od.ItemCode where od.OrderID =?");
            statement.setObject(1,id);
            ResultSet resultSet = statement.executeQuery();
            while(resultSet.next()){
                orderDetailList.add(new OrderItemDetail(
                        resultSet.getString("itemCode"),
                        resultSet.getString("description"),
                        resultSet.getDouble("unitPrice"),
                        resultSet.getInt("orderQty"),
                        resultSet.getInt("discount")
                ));
            }

            return orderDetailList;
        } catch (SQLException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("SQL Error");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
        return null;
    }

    @Override
    public boolean confirmOrder(String oid, ObservableList<OrderItemDetail> orderDetailList) {
        Connection connection=null;

        try {
            connection = DBConnection.getInstance().getConnection();
            connection.setAutoCommit(false);
            PreparedStatement statement = connection.prepareStatement("insert into orderdetail values(?,?,?,?)");
            PreparedStatement statement1 = connection.prepareStatement("select * from orderdetail where OrderID=?");
            statement1.setObject(1,oid);
            ResultSet rst1 = statement1.executeQuery();

            while (rst1.next()) {
                String icode=rst1.getString("itemCode");
                int oqty=rst1.getInt("orderQty");
                boolean isExist=false;

                for(OrderItemDetail item:orderDetailList){

                    if(item.getItemCode().equals(icode)){
                        isExist=true;
                        break;
                    }
                }
                if(!isExist){
                    removeItem(icode,oid,connection);
                    updateStock(icode,oqty,connection);
                }
            }



                L1:for (OrderItemDetail item : orderDetailList) {

                    if (!isOrderExist(item.getItemCode(), oid, connection)) {

                        statement.setObject(1, oid);
                        statement.setObject(2, item.getItemCode());
                        statement.setObject(3, item.getOrderQty());
                        statement.setObject(4, item.getDiscount());

                        int rst = statement.executeUpdate();



                        if (rst <= 0) {
                            connection.rollback();
                            return false;
                        } else {

                            boolean isUpdated = updateStock(item.getItemCode(), item.getOrderQty(), connection);
                            if (!isUpdated) {
                                connection.rollback();
                                return false;
                            }
                        }
                    } else {

                        if (!isItemChanged(item.getOrderQty(), item.getDiscount(), item.getItemCode(), connection, oid)) {
                            continue L1;
                        }else{
                           updateStock(item.getItemCode(), item.getOrderQty(), connection);

                        }
                    }
                }

            connection.commit();
            return true;


        } catch (SQLException e) {
            try {
                connection.rollback();
            } catch (SQLException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("SQL Error");
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("SQL Error");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("SQL Error");
                alert.setContentText(e.getMessage());
                alert.showAndWait();
            }
        }
        return false;
    }

    private void removeItem(String icode, String oid, Connection connection) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("delete from orderdetail where ItemCode=? and OrderID=?");
        statement.setObject(1, icode);
        statement.setObject(2, oid);
        int rst = statement.executeUpdate();
        if (rst <= 0) {
            connection.rollback();
        }
    }


    private boolean isItemChanged(int orderQty, int discount, String itemCode, Connection connection, String oid) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("select orderdetail.OrderQTY,orderdetail.Discount from orderdetail where OrderID=? and ItemCode=?");
        statement.setObject(1, oid);
        statement.setObject(2, itemCode);
        ResultSet resultSet = statement.executeQuery();
        while(resultSet.next()){
            int qty=resultSet.getInt("OrderQTY");
            double dis=resultSet.getDouble("Discount");

            if(qty!=orderQty){
                PreparedStatement statement1 = connection.prepareStatement("update orderdetail set OrderQTY=? where OrderID=?");
                statement1.setObject(1, orderQty);
                statement1.setObject(2, oid);
                int rst = statement1.executeUpdate();
                return true;
            }else if(dis!=discount){
                PreparedStatement statement1 = connection.prepareStatement("update orderdetail set Discount=? where OrderID=?");
                statement1.setObject(1, discount);
                statement1.setObject(2, oid);
                int rst = statement1.executeUpdate();
                return true;
            }else {

                return false;
            }
        }

        return false;
    }

    private boolean isOrderExist(String itemCode, String oid, Connection connection) throws SQLException {
        PreparedStatement statement = connection.prepareStatement("select * from orderdetail where OrderID=? and ItemCode=?");
        statement.setObject(1, oid);
        statement.setObject(2, itemCode);
        ResultSet resultSet = statement.executeQuery();
        if(resultSet.next()){
            return true;
        }
        return false;
    }



    private boolean updateStock(String itemCode, int orderQty, Connection connection) throws SQLException {



            PreparedStatement statement = connection.prepareStatement("UPDATE item set QtyOnHand=ABS(QtyOnHand-?) where ItemCode=? and QtyOnHand>=?");
            statement.setObject(1,orderQty);
            statement.setObject(2,itemCode);
            statement.setObject(3,orderQty);
            int rst = statement.executeUpdate();
            if(rst<=0){

                return false;
            }

            return true;


    }

}
