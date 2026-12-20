package edu.icet.ecom.controller.customerController;

import edu.icet.ecom.model.Customer;
import javafx.collections.ObservableList;

public interface CustomerService {
    void updateCustomer(Customer customer);

    public abstract void addCustomer(Customer customer);

    public abstract String generateCustomerID();

    ObservableList<Customer> loadCustomerDetails();

    void deleteCustomer(String custId);
}
