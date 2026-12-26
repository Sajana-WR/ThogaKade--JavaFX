package edu.icet.ecom.controller.orderDetailsController;

import com.jfoenix.controls.JFXComboBox;
import com.jfoenix.controls.JFXTextField;
import edu.icet.ecom.controller.orderManagementController.OrderService;
import edu.icet.ecom.model.Item;
import edu.icet.ecom.model.Order;
import edu.icet.ecom.model.OrderDetail;
import edu.icet.ecom.model.OrderItemDetail;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.util.ResourceBundle;

public class OrderDetailsFormController implements Initializable {

    ObservableList<String> itemIdList = FXCollections.observableArrayList();
    ObservableList<OrderItemDetail> orderDetailList = FXCollections.observableArrayList();
    OrderDetailsService orderDetailsService=new OrderDetailsController();
    @Override
    public void initialize(URL location, ResourceBundle resources) {


        itemIdList=orderDetailsService.loadItemids();
        cmbItemCode.setItems(itemIdList);

        colItemCode.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
        colQty.setCellValueFactory(new PropertyValueFactory<>("orderQty"));
        colDiscount.setCellValueFactory(new PropertyValueFactory<>("discount"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("total"));

        txtOrderQty.textProperty().addListener((observable, oldValue, newValue) -> {
           calculateItemTotal();
        });

        txtDiscount.textProperty().addListener((observable, oldValue, newValue) -> {
           calculateItemTotal();
        });



        tblOrderItemDetails.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {

            if(newValue==null){
                return;
            }


            cmbItemCode.setValue(newValue.getItemCode());
            txtOrderQty.setText(String.valueOf(newValue.getOrderQty()));
            txtDiscount.setText(String.valueOf(newValue.getDiscount()));



        });



    }

    @FXML
    private Button btnAddItem;

    @FXML
    private Button btnBack;

    @FXML
    private Button btnClear;

    @FXML
    private Button btnConfirm;

    @FXML
    private Button btnRemove;

    @FXML
    private Button btnUpdate;

    @FXML
    private JFXComboBox<String> cmbItemCode;

    @FXML
    private TableColumn<?, ?> colDescription;

    @FXML
    private TableColumn<?, ?> colDiscount;

    @FXML
    private TableColumn<?, ?> colItemCode;

    @FXML
    private TableColumn<?, ?> colQty;

    @FXML
    private TableColumn<?, ?> colTotal;

    @FXML
    private TableColumn<?, ?> colUnitPrice;

    @FXML
    private Label lblCustomerName;

    @FXML
    private Label lblDiscount;

    @FXML
    private Label lblGrandTotal;

    @FXML
    private Label lblOrderDate;

    @FXML
    private Label lblOrderId;

    @FXML
    private Label lblSubtotal;

    @FXML
    private TableView<OrderItemDetail> tblOrderItemDetails;

    @FXML
    private JFXTextField txtAvailableQty;

    @FXML
    private JFXTextField txtDescription;

    @FXML
    private JFXTextField txtDiscount;

    @FXML
    private JFXTextField txtItemTotal;

    @FXML
    private JFXTextField txtOrderQty;

    @FXML
    private JFXTextField txtPackSize;

    @FXML
    private JFXTextField txtUnitPrice;

    @FXML
    void btnAddItemOnAction(ActionEvent event) {
            int qtyOnHand=Integer.parseInt(txtAvailableQty.getText());
        try {
            String itemCode=cmbItemCode.getSelectionModel().getSelectedItem().toString();
            String description=txtDescription.getText();
            double unitPrice=Double.parseDouble(txtUnitPrice.getText());
            int orderQty=Integer.parseInt(txtOrderQty.getText());

            int discount=Integer.parseInt(txtDiscount.getText());

            if(qtyOnHand>=orderQty){
                OrderItemDetail orderItemDetail=new OrderItemDetail(itemCode,description,unitPrice,orderQty,discount);
                orderDetailList.add(orderItemDetail);
                setQuantity(orderQty);

            }else{
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Error");
                alert.setHeaderText("Error");
                alert.setContentText("Quantity exceeded cant add this item");
                alert.showAndWait();
            }


            calculateOrderTotal();

        }catch (NumberFormatException e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Number Format Error");
            alert.setContentText("Please enter a valid number.");
            alert.showAndWait();

        }



    }

    @FXML
    void btnBackOnAction(ActionEvent event) {

    }

    @FXML
    void btnClearOnAction(ActionEvent event) {

        txtDescription.clear();
        txtDiscount.clear();
        txtItemTotal.clear();
        txtOrderQty.clear();
        txtPackSize.clear();
        txtUnitPrice.clear();
        txtAvailableQty.clear();

    }

    @FXML
    void btnConfirmOnAction(ActionEvent event) {
        String oid=lblOrderId.getText();

        boolean isConfirmed=orderDetailsService.confirmOrder(oid,orderDetailList);

        if(isConfirmed){
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText("Confirmation");
            alert.setContentText("Order has been confirmed!");
            alert.showAndWait();
        }else{
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Error");
            alert.setContentText("Order has not been confirmed!");
            alert.showAndWait();


        }



    }

    @FXML
    void btnRemoveOnAction(ActionEvent event) {

        int index=tblOrderItemDetails.getSelectionModel().getSelectedIndex();
        String itemCode=tblOrderItemDetails.getItems().get(index).getItemCode();
        orderDetailList.remove(index);
        int orderQty=Integer.parseInt(txtOrderQty.getText());

        calculateOrderTotal();

        setQuantity(orderQty);






    }

    @FXML
    void btnUpdateOnAction(ActionEvent event) {
        int QtyOnHand=Integer.parseInt(txtAvailableQty.getText());
        try {
            String code = cmbItemCode.getValue();
            String description = txtDescription.getText();
            double unitPrice = Double.parseDouble(txtUnitPrice.getText());
            int orderQty = Integer.parseInt(txtOrderQty.getText());
            int discount = Integer.parseInt(txtDiscount.getText());

            int index = tblOrderItemDetails.getSelectionModel().getSelectedIndex();
            if(QtyOnHand>=orderQty){
                orderDetailList.set(index, new OrderItemDetail(code, description, unitPrice, orderQty, discount));
                calculateOrderTotal();
                setQuantity(orderQty);
            } else{
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText("Error");
                alert.setContentText("Quantity exceeded cant update this item");
                alert.showAndWait();
            }

        }catch (NumberFormatException e){
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Invalid Input");
            alert.setHeaderText("Number Format Error");
            alert.setContentText("Please enter a valid number.");
            alert.showAndWait();
        }

    }

    @FXML
    void cmbItemCodeOnAction(ActionEvent event) {
        String itemCode=cmbItemCode.getValue();
        Item item=orderDetailsService.setItems(itemCode);

        txtDescription.setText(item.getDescription());
        txtPackSize.setText(item.getPackSize());
        txtUnitPrice.setText(item.getUnitPrice()+"");
        txtAvailableQty.setText(item.getQtyOnHand()+"");



    }

    @FXML
    void txtAvailableQtyOnAction(ActionEvent event) {

    }

    @FXML
    void txtDescriptionOnAction(ActionEvent event) {

    }

    @FXML
    void txtPackSizeOnAction(ActionEvent event) {

    }

    @FXML
    void txtUnitPriceOnAction(ActionEvent event) {

    }

    public void setOrder(Order order) {

        lblOrderId.setText(order.getId());
        lblCustomerName.setText(order.getCustomerName());
        lblOrderDate.setText(order.getDate().toString());

        orderDetailList=orderDetailsService.getOrderDetails(order.getId());

        tblOrderItemDetails.setItems(orderDetailList);

        calculateOrderTotal();



    }

    public void calculateItemTotal(){


            try {
                double unitPrice = Double.parseDouble(txtUnitPrice.getText());
                int qty = Integer.parseInt(txtOrderQty.getText());
                int discount =Integer.parseInt(txtDiscount.getText());

                double subtotal = unitPrice * qty;


                double total = subtotal - subtotal * discount / 100;

                txtItemTotal.setText(String.valueOf(total));
            }catch (NumberFormatException e){
                txtItemTotal.setText("0");
            }


    }
    private void calculateOrderTotal() {

        double subtotal = 0;
        double totalDiscount = 0;
        double grandTotal = 0;

        for (OrderItemDetail item : orderDetailList) {

            double itemSubtotal =
                    item.getUnitPrice() * item.getOrderQty();

            double itemDiscount =
                    itemSubtotal * item.getDiscount() / 100;

            subtotal += itemSubtotal;
            totalDiscount += itemDiscount;
        }

        grandTotal = subtotal - totalDiscount;

        lblSubtotal.setText(String.format("%.2f", subtotal));

        lblDiscount.setText(String.format("%.2f", totalDiscount));

        lblGrandTotal.setText(String.format("%.2f", grandTotal));
    }
    public void setQuantity(int quantity) {
        int QtyOnHand=Integer.parseInt(txtAvailableQty.getText());
        int newQty=Math.abs(QtyOnHand-quantity);
        txtAvailableQty.setText(String.valueOf(newQty));
    }

}
