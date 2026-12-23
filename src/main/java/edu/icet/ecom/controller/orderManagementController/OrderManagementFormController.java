package edu.icet.ecom.controller.orderManagementController;

import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import edu.icet.ecom.controller.orderDetailsController.OrderDetailsController;
import edu.icet.ecom.controller.orderDetailsController.OrderDetailsFormController;
import edu.icet.ecom.model.Customer;
import edu.icet.ecom.model.Order;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.ResourceBundle;

public class OrderManagementFormController implements Initializable {
    Stage stage = new Stage();
    OrderDetailsFormController orderDetailsFormController;

    ObservableList<Order> orderList = FXCollections.observableArrayList();
    ObservableList<String> customerList = FXCollections.observableArrayList();


    OrderService orderService = new OrderManagementController();

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        orderList = orderService.loadOrders();
        generateOrderId();

        customerList=orderService.loadCusId();

        cmbCusId.setItems(customerList);

        cmbCusId.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue!=null){
                String name=orderService.getName(newValue);
                txtCusName.setText(name);
            }
        });

        colOrderId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colCusId.setCellValueFactory(new PropertyValueFactory<>("customerId"));
        colOrderDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colCusName.setCellValueFactory(new PropertyValueFactory<>("customerName"));

        tblOrderDeails.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if(newValue!=null){
                txtOrderId.setText(newValue.getId());
                dpOrderDate.setValue(newValue.getDate());
                cmbCusId.setValue(newValue.getCustomerId());
                txtCusName.setText(newValue.getCustomerName());
            }
        });



    }

    @FXML
    private Button btnBack;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnDelete;

    @FXML
    private Button btnManageOrderDetails;

    @FXML
    private Button btnNewOrder;

    @FXML
    private Button btnUpdate;

    @FXML
    private Button btnView;

    @FXML
    private JFXComboBox<String> cmbCusId;

    @FXML
    private TableColumn<?, ?> colCusId;

    @FXML
    private TableColumn<?, ?> colCusName;

    @FXML
    private TableColumn<?, ?> colOrderDate;

    @FXML
    private TableColumn<?, ?> colOrderId;

    @FXML
    private DatePicker dpOrderDate;

    @FXML
    private TableView<Order> tblOrderDeails;

    @FXML
    private JFXTextField txtCusName;

    @FXML
    private JFXTextField txtOrderId;

    @FXML
    void btnBackOnAction(ActionEvent event) {

    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        dpOrderDate.setValue(null);
        txtCusName.clear();
        cmbCusId.setItems(null);
        generateOrderId();

        cmbCusId.setItems(customerList);

    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        String oid=txtOrderId.getText();
        boolean isDeleted=orderService.deleteOrderId(oid);
        if(isDeleted){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Delete Order");
            alert.setHeaderText("Order Deleted");
            alert.showAndWait();

            generateOrderId();
            btnClearOnAction(event);

        }else {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Delete Order");
            alert.setHeaderText("Order Deleted");
            alert.showAndWait();
        }
    }

    @FXML
    void btnManageOrderDetailsOnAction(ActionEvent event) {

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/OrderDetails.fxml"));
            stage.setScene(new Scene(loader.load()));
            stage.show();


            String oid=txtOrderId.getText();
            LocalDate date=dpOrderDate.getValue();
            String cusId=cmbCusId.getValue();
            String cusName=txtCusName.getText();

            Order order=new Order(oid,date,cusId,cusName);



            OrderDetailsFormController orderDetailsFormController=loader.getController();
            orderDetailsFormController.setOrder(order);






        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void btnNewOrderOnAction(ActionEvent event) {
        String id=txtOrderId.getText();
        LocalDate date=dpOrderDate.getValue();
        String customerID=cmbCusId.getValue();
        String customerName=txtCusName.getText();

        Order order=new Order(id,date,customerID,customerName);

        boolean isAdded=orderService.addOrder(order);

        if(isAdded){
            generateOrderId();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Order Created");
            alert.setHeaderText("Order Created");
            alert.showAndWait();

            dpOrderDate.setValue(null);
            cmbCusId.setValue(null);
            txtCusName.setText(null);
        }else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error adding order");
            alert.setContentText("Order already exists");
            alert.showAndWait();
        }

    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        String id=txtOrderId.getText();
        LocalDate date=dpOrderDate.getValue();
        String customerID=cmbCusId.getValue();
        String customerName=txtCusName.getText();

        Order order=new Order(id,date,customerID,customerName);

        boolean isUpdated=orderService.updateOrder(order);
        if (isUpdated){
            generateOrderId();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Order Updated");
            alert.setHeaderText("Order Updated");
            alert.showAndWait();

        }else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error updating order");
            alert.setContentText("Order already exists");
            alert.showAndWait();

        }
    }

    @FXML
    void btnViewOnAction(ActionEvent event) {
        tblOrderDeails.setItems(orderList);
    }

    @FXML
    void txtOrderIdOnAction(ActionEvent event) {

    }
    void generateOrderId(){
        String oid=orderService.generateId();
        txtOrderId.setText(oid);
    }

}
