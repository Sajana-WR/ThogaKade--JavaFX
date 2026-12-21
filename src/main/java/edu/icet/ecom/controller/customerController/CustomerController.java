package edu.icet.ecom.controller.customerController;

import edu.icet.ecom.db.DBConnection;
import edu.icet.ecom.model.Customer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class CustomerController implements CustomerService{
    ObservableList<Customer> customerList = FXCollections.observableArrayList();

    @Override
    public boolean updateCustomer(Customer customer) {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement statement = connection.prepareStatement("UPDATE Customer set CustTitle=?,CustName=?,DOB=?,salary=?,CustAddress=?,City=?,Province=?,PostalCode=? where CustID=?");
            statement.setObject(1, customer.getTitle());
            statement.setObject(2, customer.getName());
            statement.setObject(3, customer.getDob());
            statement.setObject(4, customer.getSalary());
            statement.setObject(5, customer.getAddress());
            statement.setObject(6, customer.getCity());
            statement.setObject(7, customer.getProvince());
            statement.setObject(8, customer.getPostalCode());
            statement.setObject(9, customer.getId());

            int rst = statement.executeUpdate();

            if (rst > 0) {
                loadCustomerDetails();
                return true;
            }else{
                return false;
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean addCustomer(Customer customer) {
        try {
            Connection conn= DBConnection.getInstance().getConnection();
            PreparedStatement stm=conn.prepareStatement("INSERT INTO Customer VALUES(?,?,?,?,?,?,?,?,?)");
            stm.setObject(1,customer.getId());
            stm.setObject(2,customer.getTitle());
            stm.setObject(3,customer.getName());
            stm.setObject(4,customer.getDob());
            stm.setObject(5,customer.getSalary());
            stm.setObject(6,customer.getAddress());
            stm.setObject(7,customer.getCity());
            stm.setObject(8,customer.getProvince());
            stm.setObject(9,customer.getPostalCode());

            int rst = stm.executeUpdate();
            if (rst > 0) {
                loadCustomerDetails();
                return true;
            }else  {
                return false;
            }


        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public String generateCustomerID() {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/thogakadejavafx", "root", "1234");
            PreparedStatement statement = conn.prepareStatement("select * from customer order by custid desc limit 1");
            ResultSet resultSet = statement.executeQuery();

            if(resultSet.next()){
                String lastId=resultSet.getString("custid");
                int id=Integer.parseInt(lastId.substring(1));

                String newId=String.format("C%03d",++id);
                return newId;
            }else {
                return "C001";
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ObservableList<Customer> loadCustomerDetails() {
        try {
            Connection connection = DBConnection.getInstance().getConnection();
            PreparedStatement statement = connection.prepareStatement("select * from customer");
            ResultSet resultSet = statement.executeQuery();
            customerList.clear();
            while (resultSet.next()){
                customerList.add(new Customer(
                        resultSet.getString("CustID"),
                        resultSet.getString("CustTitle"),
                        resultSet.getString("CustName"),
                        resultSet.getDate("DOB"),
                        resultSet.getDouble("salary"),
                        resultSet.getString("CustAddress"),
                        resultSet.getString("City"),
                        resultSet.getString("Province"),
                        resultSet.getString("PostalCode")
                ));
            }
            return customerList;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean deleteCustomer(String custId) {
        try {
            PreparedStatement statement = DBConnection.getInstance().getConnection().prepareStatement("delete from customer where custID=?");
            statement.setObject(1, custId);
            int rst = statement.executeUpdate();
            if (rst > 0) {
                loadCustomerDetails();
                return true;

            }else{
                return false;
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
