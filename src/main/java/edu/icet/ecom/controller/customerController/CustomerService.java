package edu.icet.ecom.controller.customerController;

import edu.icet.ecom.model.Customer;
import javafx.collections.ObservableList;

public interface CustomerService {
    public abstract void addCustomer(Customer customer);

    public abstract String generateCustomerID();

    ObservableList<Customer> loadCustomerDetails();
}
