package edu.icet.ecom.controller.orderManagementController;

import edu.icet.ecom.model.Order;
import javafx.collections.ObservableList;

public interface OrderService {
    ObservableList<Order> loadOrders();



    String generateId();

    ObservableList<String> loadCusId();

    String getName(String newValue);

    boolean addOrder(Order order);

    boolean updateOrder(Order order);

    boolean deleteOrderId(String oid);


}
