package edu.icet.ecom.controller.orderManagementController;

import edu.icet.ecom.model.Customer;
import edu.icet.ecom.model.Order;
import javafx.collections.ObservableList;

public interface OrderService {
    ObservableList<Order> loadOrders();



    String generateId();

    ObservableList<String> loadCusId();

    String getName(String newValue);
}
