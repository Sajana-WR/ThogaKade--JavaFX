package edu.icet.ecom.controller.orderDetailsController;

import edu.icet.ecom.model.Item;
import edu.icet.ecom.model.OrderDetail;
import edu.icet.ecom.model.OrderItemDetail;
import javafx.collections.ObservableList;

public interface OrderDetailsService {
 

    ObservableList<String> loadItemids();

    Item setItems(String itemCode);

    ObservableList<OrderItemDetail> getOrderDetails(String id);


    boolean confirmOrder(String oid, ObservableList<OrderItemDetail> orderDetailList);


}
