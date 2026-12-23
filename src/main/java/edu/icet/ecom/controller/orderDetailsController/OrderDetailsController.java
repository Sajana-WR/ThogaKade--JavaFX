package edu.icet.ecom.controller.orderDetailsController;

import edu.icet.ecom.db.DBConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderDetailsController implements OrderDetailsService{
    ObservableList<String> orderDetailList= FXCollections.observableArrayList();

    @Override
    public ObservableList<String> loadItems() {
        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("select * from item");
            ResultSet resultSet = statement.executeQuery();
            while(resultSet.next()){
                orderDetailList.add(resultSet.getString(1));

            }

            return orderDetailList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
