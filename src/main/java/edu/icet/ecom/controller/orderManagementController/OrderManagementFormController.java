package edu.icet.ecom.controller.orderManagementController;

import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import edu.icet.ecom.model.Customer;
import edu.icet.ecom.model.Order;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class OrderManagementFormController implements Initializable {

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

    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {

    }

    @FXML
    void btnManageOrderDetailsOnAction(ActionEvent event) {

    }

    @FXML
    void btnNewOrderOnAction(ActionEvent event) {

    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {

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
