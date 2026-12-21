package edu.icet.ecom.controller.customerController;

import edu.icet.ecom.model.Customer;
import javafx.collections.ObservableList;

public interface CustomerService {
    boolean updateCustomer(Customer customer);

    public abstract boolean addCustomer(Customer customer);

    public abstract String generateCustomerID();

    ObservableList<Customer> loadCustomerDetails();

    boolean deleteCustomer(String custId);
}
