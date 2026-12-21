package edu.icet.ecom.controller.itemController;

import com.jfoenix.controls.JFXTextField;
import edu.icet.ecom.model.Item;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class ItemManagementFormController implements Initializable{


    ItemService itemService=new ItemManagementController();
    ObservableList<Item> itemLis= FXCollections.observableArrayList();

    @FXML
    private Button btnAdd;

    @FXML
    private Button btnBack;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnUpdate;

    @FXML
    private Button btnView;

    @FXML
    private TableColumn<?, ?> colDescription;

    @FXML
    private TableColumn<?, ?> colItemCode;

    @FXML
    private TableColumn<?, ?> colPackSize;

    @FXML
    private TableColumn<?, ?> colQtyOnHand;

    @FXML
    private TableColumn<?, ?> colUnitPrice;

    @FXML
    private TableView<Item> tblItemDetails;

    @FXML
    private JFXTextField txtDescription;

    @FXML
    private JFXTextField txtItemCode;

    @FXML
    private JFXTextField txtPackSize;

    @FXML
    private JFXTextField txtQtyOnHand;

    @FXML
    private JFXTextField txtUnitPrice;

    @FXML
    void btnAddOnAction(ActionEvent event) {
        String itemCode = txtItemCode.getText();
        String description = txtDescription.getText();
        String packSize = txtPackSize.getText();
        double unitPrice = Double.parseDouble(txtUnitPrice.getText());
        int QtyOnHand = Integer.parseInt(txtQtyOnHand.getText());

        Item item=new Item(itemCode,description,packSize,unitPrice,QtyOnHand);
        boolean isAdded=itemService.addItem(item);

        generateItemCodee();


        txtDescription.setText("");
        txtPackSize.setText("");
        txtQtyOnHand.setText("");
        txtUnitPrice.setText("");







    }

    @FXML
    void btnBackOnAction(ActionEvent event) {

    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        txtDescription.setText("");
        //txtItemCode.setText("");
        txtPackSize.setText("");
        txtQtyOnHand.setText("");
        txtUnitPrice.setText("");

    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        String code = txtItemCode.getText();
        boolean isDeleted=itemService.deleteItem(code);
        if(isDeleted==true){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Delete Item");
            alert.setHeaderText("Success");
            alert.setContentText("Item has been deleted");
            alert.showAndWait();

            btnClearOnAction(event);
        }else{
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Delete Item");
            alert.setHeaderText("Error");
            alert.setContentText("Item has been deleted");
            alert.showAndWait();
        }
    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        String code=txtItemCode.getText();
        String description=txtDescription.getText();
        String packSize=txtPackSize.getText();
        double unitPrice=Double.parseDouble(txtUnitPrice.getText());
        int QtyOnHand=Integer.parseInt(txtQtyOnHand.getText());

        Item item=new Item(code,description,packSize,unitPrice,QtyOnHand);

        boolean isUpdated=itemService.updateItem(item);
        if (isUpdated==true){
            generateItemCodee();



            txtDescription.setText("");
            txtPackSize.setText("");
            txtQtyOnHand.setText("");
            txtUnitPrice.setText("");


            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Item Updated");
            alert.setHeaderText("Item Updated");
            alert.setContentText("Item Updated Successfully");
            alert.showAndWait();
        }else{
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Item Not Updated");
            alert.setHeaderText("Item Not Updated");
            alert.setContentText("Item Not Updated Successfully");
            alert.showAndWait();
        }
    }

    @FXML
    void btnViewOnAction(ActionEvent event) {
        tblItemDetails.setItems(itemLis);

    }

    @FXML
    void txtItemCodeOnAction(ActionEvent event) {

    }
    void generateItemCodee(){
        String code=itemService.generateItemCode();
        txtItemCode.setText(code);
    }


    @Override
    public void initialize(URL location, ResourceBundle resources) {

        itemLis = itemService.loadItems();
        generateItemCodee();


        colItemCode.setCellValueFactory(new PropertyValueFactory<>("code"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colPackSize.setCellValueFactory(new PropertyValueFactory<>("packSize"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colQtyOnHand.setCellValueFactory(new PropertyValueFactory<>("QtyOnHand"));


        tblItemDetails.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue)->{
           if(newValue!=null){
               txtItemCode.setText(newValue.getCode());
                txtDescription.setText(newValue.getDescription());
                txtPackSize.setText(newValue.getPackSize());
                txtQtyOnHand.setText(String.valueOf(newValue.getQtyOnHand()));
                txtUnitPrice.setText(String.valueOf(newValue.getUnitPrice()));

           }
        });


    }

}
