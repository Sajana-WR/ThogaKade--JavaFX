package edu.icet.ecom.controller.itemController;

import edu.icet.ecom.db.DBConnection;
import edu.icet.ecom.model.Item;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ItemManagementController implements ItemService{

    ObservableList<Item> itemList = FXCollections.observableArrayList();

    @Override
    public boolean addItem(Item item) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement statement = connection.prepareStatement("INSERT INTO item values (?,?,?,?,?)");
            statement.setObject(1,item.getCode());
            statement.setObject(2,item.getDescription());
            statement.setObject(3,item.getPackSize());
            statement.setObject(4,item.getUnitPrice());
            statement.setObject(5,item.getQtyOnHand());
            int rst = statement.executeUpdate();
            if (rst > 0) {
                loadItems();
                return true;
            }else  {
                return false;
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public ObservableList<Item> loadItems() {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            ResultSet resultSet = connection.prepareStatement("SELECT * FROM item").executeQuery();

            itemList.clear();
            while (resultSet.next()) {
                String code = resultSet.getString("ItemCode");
                String description = resultSet.getString("Description");
                String packSize = resultSet.getString("PackSize");
                double unitPrice = resultSet.getDouble("UnitPrice");
                int qtyOnHand = resultSet.getInt("QtyOnHand");

                

                itemList.add(new Item(
                        code,
                        description,
                        packSize,
                        unitPrice,
                        qtyOnHand
                ));


            }
            return itemList;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String generateItemCode() {
        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("SELECT * from item order by ItemCode desc limit 1");
            ResultSet resultSet = statement.executeQuery();
            if(resultSet.next()) {
                String code = resultSet.getString("ItemCode");
                int Itemcode= Integer.parseInt(code.substring(1));
                Itemcode++;
                String codee=String.format("P%03d",Itemcode);
                return codee;
            }else{
                return "P001";
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean updateItem(Item item) {
        try {
            PreparedStatement statement=DBConnection.getInstance().getConnection().prepareStatement("update item set Description=?,PackSize=?,UnitPrice=?,QtyOnHand=? where ItemCode=?");

            statement.setObject(1,item.getDescription());
            statement.setObject(2,item.getPackSize());
            statement.setObject(3,item.getUnitPrice());
            statement.setObject(4,item.getQtyOnHand());
            statement.setObject(5,item.getCode());
            int rst = statement.executeUpdate();
            if (rst > 0) {
                loadItems();
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return false;
    }

    @Override
    public boolean deleteItem(String code) {
        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("delete from item where ItemCode=?");
            statement.setObject(1, code);
            int rst= statement.executeUpdate();
            if (rst > 0) {
                loadItems();
                return true;
            }else{
                return false;
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
