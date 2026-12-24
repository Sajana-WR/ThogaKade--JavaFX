package edu.icet.ecom.controller.orderManagementController;

import edu.icet.ecom.model.Order;
import javafx.collections.FXCollections;
import edu.icet.ecom.db.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

import javafx.collections.ObservableList;

public class OrderManagementController implements OrderService {
    ObservableList<Order> orderList = FXCollections.observableArrayList();
    ObservableList<String> customerList = FXCollections.observableArrayList();

    @Override
    public ObservableList<Order> loadOrders() {
        try {
            PreparedStatement preparedStatement = DBConnection.getInstance().getConnection().prepareStatement("SELECT o.OrderID, o.OrderDate, o.CustID, c.CustName FROM orders o LEFT JOIN customer c ON o.CustID = c.CustID");
            ResultSet resultSet = preparedStatement.executeQuery();
            orderList.clear();
            while (resultSet.next()) {
                String id = resultSet.getString("OrderID");
                LocalDate date = resultSet.getDate("OrderDate").toLocalDate();
                String customerId = resultSet.getString("CustID");
                String customerName = resultSet.getString("CustName");
                Order order = new Order(id, date, customerId, customerName);
                orderList.add(order);

            }
            return orderList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String generateId() {
        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("select * from orders order by OrderID desc limit 1");
            statement.executeQuery();
            ResultSet resultSet = statement.getResultSet();
            if (resultSet.next()) {
                String id = resultSet.getString("OrderID");
                int oid=Integer.parseInt(id.substring(1));
                oid++;
                String OrderId=String.format("D%03d", oid);



                return OrderId;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return "D001";
    }

    @Override
    public ObservableList<String> loadCusId() {
        try {
            Connection conn = DBConnection.getInstance().getConnection();
            PreparedStatement statement = conn.prepareStatement("select CustId from customer");
            statement.executeQuery();
            ResultSet resultSet = statement.getResultSet();
            while(resultSet.next()) {
                String id = resultSet.getString("CustId");

                customerList.add(id);
            }

            return customerList;


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String getName(String newValue) {
        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("select CustName from customer where CustID=?");
            statement.setString(1, newValue);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                String name = resultSet.getString("CustName");
                return name;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return "";
    }

    @Override
    public boolean addOrder(Order order) {
        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("insert into orders values (?,?,?)");
            statement.setObject(1,order.getId());
            statement.setObject(2,order.getDate());
            statement.setObject(3,order.getCustomerId());
            int rst = statement.executeUpdate();
            if (rst > 0) {


                loadOrders();

                return true;


            }else  {
                return false;
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public boolean updateOrder(Order order) {

        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("update orders set OrderDate=?,CustID=? where OrderID=?");
            statement.setObject(1, order.getDate());
            statement.setObject(2, order.getCustomerId());
            statement.setObject(3, order.getId());
            int rst = statement.executeUpdate();
            if (rst > 0) {
                loadOrders();
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return false;
    }

    @Override
    public boolean deleteOrderId(String oid) {
        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("delete from orders where OrderID=?");
            statement.setObject(1, oid);
            int rst = statement.executeUpdate();
            if (rst > 0) {
                loadOrders();
                return true;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return false;
    }


}
