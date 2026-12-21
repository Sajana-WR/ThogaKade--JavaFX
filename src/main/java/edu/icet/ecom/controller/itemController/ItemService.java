package edu.icet.ecom.controller.itemController;

import edu.icet.ecom.model.Item;
import javafx.collections.ObservableList;

public interface ItemService {


    boolean addItem(Item item);

    ObservableList<Item> loadItems();

    String generateItemCode();

    boolean updateItem(Item item);

    boolean deleteItem(String code);
}
