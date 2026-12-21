package edu.icet.ecom.controller.customerController;

import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import edu.icet.ecom.model.Customer;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.*;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class CustomerManagementFormController implements Initializable {

    CustomerService customerService=new CustomerController();
    ObservableList<Customer> customerList= FXCollections.observableArrayList();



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
    private JFXComboBox<String> cmbProvince;

    @FXML
    private JFXComboBox<String> cmbTitle;

    @FXML
    private TableColumn<?, ?> colAddress;

    @FXML
    private TableColumn<?, ?> colCity;

    @FXML
    private TableColumn<?, ?> colCusId;

    @FXML
    private TableColumn<?, ?> colDOB;

    @FXML
    private TableColumn<?, ?> colName;

    @FXML
    private TableColumn<?, ?> colPostal;

    @FXML
    private TableColumn<?, ?> colProvince;

    @FXML
    private TableColumn<?, ?> colSalary;

    @FXML
    private TableColumn<?, ?> colTitle;

    @FXML
    private DatePicker dpDob;

    @FXML
    private TableView<Customer> tblCustomerDetails;

    @FXML
    private JFXTextField txtAddress;

    @FXML
    private JFXTextField txtCity;

    @FXML
    private JFXTextField txtCusId;

    @FXML
    private JFXTextField txtName;

    @FXML
    private JFXTextField txtPostal;

    @FXML
    private JFXTextField txtSalary;

    @FXML
    void btnAddOnAction(ActionEvent event) {
        String id=txtCusId.getText();
        String title=cmbTitle.getSelectionModel().getSelectedItem().toString();
        String name=txtName.getText();
        Date dob= Date.valueOf(dpDob.getValue());
        double salary=Double.parseDouble(txtSalary.getText());
        String address=txtAddress.getText();
        String city=txtCity.getText();
        String province=cmbProvince.getSelectionModel().getSelectedItem().toString();
        String postal=txtPostal.getText();

        Customer customer=new Customer(id,title,name,dob,salary,address,city,province,postal);


        boolean isAdded = customerService.addCustomer(customer);
        if (isAdded){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Customer Added");
            alert.setHeaderText("Customer Added");
            alert.showAndWait();

        } else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Customer Not Added");
            alert.showAndWait();


        }

        generateId();

        cmbTitle.getSelectionModel().clearSelection();
        txtName.clear();
        dpDob.setValue(null);
        txtSalary.clear();
        txtAddress.clear();
        txtCity.clear();
        cmbProvince.getSelectionModel().clearSelection();
        txtPostal.clear();
    }

    @FXML
    void btnBackOnAction(ActionEvent event) {
        Stage stage = (Stage) btnBack.getScene().getWindow();
        stage.close();
    }

    @FXML
    void btnClearOnAction(ActionEvent event) {
        cmbTitle.getSelectionModel().clearSelection();
        txtName.clear();
        dpDob.setValue(null);
        txtSalary.clear();
        txtAddress.clear();
        txtCity.clear();
        cmbProvince.getSelectionModel().clearSelection();
        txtPostal.clear();

        generateId();

    }

    @FXML
    void btnDeleteOnAction(ActionEvent event) {
        String CustId=txtCusId.getText();
        boolean isDeleted=customerService.deleteCustomer(CustId);
        if (isDeleted){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Customer Deleted");
            alert.setHeaderText("Customer Deleted");
            alert.showAndWait();

        }else {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Customer Not Deleted");
            alert.showAndWait();

        }



        generateId();
        cmbTitle.getSelectionModel().clearSelection();
        txtName.clear();
        dpDob.setValue(null);
        txtSalary.clear();
        txtAddress.clear();
        txtCity.clear();
        cmbProvince.getSelectionModel().clearSelection();
        txtPostal.clear();



    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        String CusId = txtCusId.getText();
        String title=cmbTitle.getSelectionModel().getSelectedItem().toString();
        String name=txtName.getText();
        Date dob= Date.valueOf(dpDob.getValue());
        double salary=Double.parseDouble(txtSalary.getText());
        String address=txtAddress.getText();
        String city=txtCity.getText();
        String province=cmbProvince.getSelectionModel().getSelectedItem().toString();
        String postal=txtPostal.getText();

        Customer customer=new Customer(CusId,title,name,dob,salary,address,city,province,postal);

        boolean isUpdate=customerService.updateCustomer(customer);





    }

    @FXML
    void btnViewOnAction(ActionEvent event) {

        tblCustomerDetails.setItems(customerList);
    }

    @FXML
    void cmbProvinceOnAction(ActionEvent event) {

    }


    @FXML
    void tblCustomerDetailsOnAction(ActionEvent event) {

    }
    public void generateId(){
        String newId = customerService.generateCustomerID();
        txtCusId.setText(newId);
    }

    private void setCustomerDetails(Customer newValue) {
        txtCusId.setText(newValue.getId());
        cmbTitle.getSelectionModel().select(newValue.getTitle());
        txtName.setText(newValue.getName());
        dpDob.setValue(new java.sql.Date(newValue.getDob().getTime()).toLocalDate());
        txtSalary.setText(String.valueOf(newValue.getSalary()));
        txtAddress.setText(newValue.getAddress());
        txtCity.setText(newValue.getCity());
        cmbProvince.getSelectionModel().select(newValue.getProvince());
        txtPostal.setText(newValue.getPostalCode());
    }



    @Override
    public void initialize(URL location, ResourceBundle resources) {
        generateId();


        cmbTitle.getItems().addAll("Mr","Mrs");
        cmbProvince.getItems().addAll(
                "Western",
                "Central",
                "Southern",
                "Northern",
                "Eastern",
                "North Western",
                "North Central",
                "Uva",
                "Sabaragamuwa");


        customerList=customerService.loadCustomerDetails();

        colCusId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colTitle.setCellValueFactory(new PropertyValueFactory<>("Title"));
        colName.setCellValueFactory(new PropertyValueFactory<>("Name"));
        colDOB.setCellValueFactory(new PropertyValueFactory<>("dob"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("Salary"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("Address"));
        colCity.setCellValueFactory(new PropertyValueFactory<>("City"));
        colProvince.setCellValueFactory(new PropertyValueFactory<>("Province"));
        colPostal.setCellValueFactory(new PropertyValueFactory<>("postalCode"));

        tblCustomerDetails.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
                    if (newValue != null) {
                        setCustomerDetails(newValue);
                    }
                });
    }


}
