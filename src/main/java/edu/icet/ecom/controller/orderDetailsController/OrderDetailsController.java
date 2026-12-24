package edu.icet.ecom.controller.orderDetailsController;

import edu.icet.ecom.db.DBConnection;
import edu.icet.ecom.model.Item;
import edu.icet.ecom.model.OrderDetail;
import edu.icet.ecom.model.OrderItemDetail;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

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
            throw new RuntimeException(e);
        }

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
            throw new RuntimeException(e);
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
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean addOrderItemDetails(OrderItemDetail orderItemDetail) {
        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return true;
    }
}
