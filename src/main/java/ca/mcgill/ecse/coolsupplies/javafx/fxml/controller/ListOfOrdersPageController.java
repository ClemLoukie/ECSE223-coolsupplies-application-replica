package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureOrderController;

import ca.mcgill.ecse.coolsupplies.controller.TOOrder;
import ca.mcgill.ecse.coolsupplies.controller.TOOrderItems;
import ca.mcgill.ecse.coolsupplies.controller.TOGradeBundle;
import ca.mcgill.ecse.coolsupplies.javafx.fxml.controller.MainPageController.StudentTableRow;
import ca.mcgill.ecse.coolsupplies.javafx.fxml.controller.OrderPageController.OrderItemsTableRow;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.input.MouseEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.IOException;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ListOfOrdersPageController {

  @FXML // fx:id="adminButton"
  private Button adminButton; // Value injected by FXMLLoader

  @FXML // fx:id="authCodeColumn"
  private TableColumn<OrderTableRow, String> authCodeColumn; // Value injected by FXMLLoader

  @FXML // fx:id="bundleDiscountColumn"
  private TableColumn<OrderBundlesTableRow, String> bundleDiscountColumn; // Value injected by FXMLLoader

  @FXML // fx:id="bundleGradeLevelColumn"
  private TableColumn<OrderBundlesTableRow, String> bundleGradeLevelColumn; // Value injected by FXMLLoader

  @FXML // fx:id="bundleNameColumn"
  private TableColumn<OrderBundlesTableRow, String> bundleNameColumn; // Value injected by FXMLLoader

  @FXML // fx:id="bundleQuantityColumn"
  private TableColumn<OrderBundlesTableRow, Integer> bundleQuantityColumn; // Value injected by FXMLLoader

  @FXML // fx:id="dateColumn"
  private TableColumn<OrderTableRow, String> dateColumn; // Value injected by FXMLLoader

  @FXML // fx:id="itemDiscountColumn"
  private TableColumn<OrderItemsTableRow, String> itemDiscountColumn; // Value injected by FXMLLoader

  @FXML // fx:id="itemGradeBundleColumn"
  private TableColumn<OrderItemsTableRow, String> itemGradeBundleColumn; // Value injected by FXMLLoader

  @FXML // fx:id="itemNameColumn"
  private TableColumn<OrderItemsTableRow, String> itemNameColumn; // Value injected by FXMLLoader

  @FXML // fx:id="itemPriceColumn"
  private TableColumn<OrderItemsTableRow, Double> itemPriceColumn; // Value injected by FXMLLoader

  @FXML // fx:id="itemQuantityColumn"
  private TableColumn<OrderItemsTableRow, Integer> itemQuantityColumn; // Value injected by FXMLLoader

  @FXML // fx:id="levelColumn"
  private TableColumn<OrderTableRow, String> levelColumn; // Value injected by FXMLLoader

  @FXML // fx:id="manageOrdersButton"
  private Button manageOrdersButton; // Value injected by FXMLLoader

  @FXML // fx:id="numberColumn"
  private TableColumn<OrderTableRow, Integer> numberColumn; // Value injected by FXMLLoader

  @FXML // fx:id="orderBundlesTableView"
  private TableView<OrderBundlesTableRow> orderBundlesTableView; // Value injected by FXMLLoader

  @FXML // fx:id="orderItemsTableView"
  private TableView<OrderItemsTableRow> orderItemsTableView; // Value injected by FXMLLoader

  @FXML // fx:id="orderManagementMenuVBox"
  private VBox orderManagementMenuVBox; // Value injected by FXMLLoader

  @FXML // fx:id="orderTableView"
  private TableView<OrderTableRow> orderTableView; // Value injected by FXMLLoader

  @FXML // fx:id="ordersButton"
  private Button ordersButton; // Value injected by FXMLLoader

  @FXML // fx:id="parentEmailColumn"
  private TableColumn<OrderTableRow, String> parentEmailColumn; // Value injected by FXMLLoader

  @FXML // fx:id="penaltyCodeColumn"
  private TableColumn<OrderTableRow, String> penaltyCodeColumn; // Value injected by FXMLLoader

  @FXML // fx:id="returnHomeButton"
  private Button returnHomeButton; // Value injected by FXMLLoader

  @FXML // fx:id="statusColumn"
  private TableColumn<OrderTableRow, String> statusColumn; // Value injected by FXMLLoader

  @FXML // fx:id="studentNameColumn"
  private TableColumn<OrderTableRow, String> studentNameColumn; // Value injected by FXMLLoader

  @FXML // fx:id="totalPriceColumn"
  private TableColumn<OrderTableRow, Double> totalPriceColumn; // Value injected by FXMLLoader

  @FXML
  public void initialize() {
    initializeListOfOrders();
    initializeListOfOrderItems();
    initializeListOfOrderBundles();
    updateListOfOrders();

    // Add a listener to handle row selection in the orders table
    orderTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
      if (newSelection != null) {
        int orderNumber = newSelection.getNumber();
        updateListOfOrderItems(orderNumber);
        updateListOfOrderBundles(orderNumber);
      }
    });
  }

  // Method to initialize the list of orders table
  private void initializeListOfOrders() {
    // Bind properties to the FXML-defined columns
    parentEmailColumn.setCellValueFactory(new PropertyValueFactory<>("parentEmail"));
    studentNameColumn.setCellValueFactory(new PropertyValueFactory<>("studentName"));
    statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    numberColumn.setCellValueFactory(new PropertyValueFactory<>("number"));
    dateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
    levelColumn.setCellValueFactory(new PropertyValueFactory<>("level"));
    authCodeColumn.setCellValueFactory(new PropertyValueFactory<>("authCode"));
    penaltyCodeColumn.setCellValueFactory(new PropertyValueFactory<>("penaltyCode"));
    totalPriceColumn.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
  }

  // Method to initialize the list of order items table
  private void initializeListOfOrderItems() {
    // Bind properties to the FXML-defined columns
    itemQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
    itemNameColumn.setCellValueFactory(new PropertyValueFactory<>("item"));
    itemGradeBundleColumn.setCellValueFactory(new PropertyValueFactory<>("gradeBundle"));
    itemPriceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
    itemDiscountColumn.setCellValueFactory(new PropertyValueFactory<>("discount"));
  }

  // Method to initialize the list of order bundles table
  private void initializeListOfOrderBundles() {
    // Bind properties to the FXML-defined columns
    bundleQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
    bundleNameColumn.setCellValueFactory(new PropertyValueFactory<>("bundleName"));
    bundleGradeLevelColumn.setCellValueFactory(new PropertyValueFactory<>("gradeLevel"));
    bundleDiscountColumn.setCellValueFactory(new PropertyValueFactory<>("discount"));
  }

  // Method to update the list of orders table
  private void updateListOfOrders() {
    List<TOOrder> orders = CoolSuppliesFeatureOrderController.viewOrders();
    List<OrderTableRow> rows = orders.stream().map(order -> {
      return new OrderTableRow(order.getParentName(), order.getStudentName(), order.getStatus(), order.getOrderNumber(),
          order.getDate(), order.getLevel(), order.getAuthorizationCode(), order.getPenaltyAuthorizationCode(),
          order.getTotalPrice());
    }).toList();

    orderTableView.setItems(FXCollections.observableArrayList(rows));
  }

  // Method to update the list of order items table
  private void updateListOfOrderItems(int orderNumber) {
    List<TOOrderItems> orderItems = CoolSuppliesFeatureOrderController.viewOrder(orderNumber).getOrderItems();
    List<OrderItemsTableRow> rows = orderItems.stream().map(orderItem -> {
      return new OrderItemsTableRow(Integer.parseInt(orderItem.getQuantity()), orderItem.getItemName(),
          orderItem.getGradeBundleName(), Double.parseDouble(orderItem.getPrice()), orderItem.getDiscount());
    }).toList();

    orderItemsTableView.setItems(FXCollections.observableArrayList(rows));
  }

  // Method to update the list of order bundles table
  private void updateListOfOrderBundles(int orderNumber) {
    // NOT IMPLEMENTED YET
    List<TOOrderItems> orderItems = CoolSuppliesFeatureOrderController.viewOrderBundles(orderNumber);
    List<OrderBundlesTableRow> rows = orderItems.stream().map(orderItem -> {
      return new OrderBundlesTableRow(Integer.parseInt(orderItem.getQuantity()), orderItem.getItemName(),
              orderItem.getGradeBundleName(), orderItem.getDiscount());
    }).toList();

    orderBundlesTableView.setItems(FXCollections.observableArrayList(rows));
  }

  @FXML
  void adminClicked(ActionEvent event) {
    try {
      // Load the ListOfOrdersPage.fxml
      FXMLLoader loader = new FXMLLoader(
          getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/pages/ChangeAdminPassword.fxml"));
      Parent listOfOrdersPage = loader.load();

      // Get the current stage
      Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

      // Set the new scene
      stage.setScene(new Scene(listOfOrdersPage));
      stage.show();

    } catch (IOException e) {
      // Handle the exception
      e.printStackTrace();
      ViewUtils.showError("Unable to load the Admin Password Change page.");
    }
  }

  @FXML
  void manageOrdersClicked(ActionEvent event) {
    try {
      // Load the OrderPage.fxml
      FXMLLoader loader = new FXMLLoader(
          getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/pages/OrderPage.fxml"));
      Parent orderPage = loader.load();

      // Get the current stage
      Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

      // Set the new scene
      stage.setScene(new Scene(orderPage));
      stage.show();

    } catch (IOException e) {
      // Handle the exception
      e.printStackTrace();
      ViewUtils.showError("Unable to load the Order Management page.");
    }
  }

  @FXML
  void ordersClicked(ActionEvent event) {
    // do nothing, we are currently on the orders page
  }

  @FXML
  void returnHomeClicked(ActionEvent event) {
    try {
      // Load the MainPage.fxml
      FXMLLoader loader = new FXMLLoader(
          getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/MainPage.fxml"));
      Parent listOfOrdersPage = loader.load();

      // Get the current stage
      Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

      // Set the new scene
      stage.setScene(new Scene(listOfOrdersPage));
      stage.show();

    } catch (IOException e) {
      // Handle the exception
      e.printStackTrace();
      ViewUtils.showError("Unable to load the List of Orders page.");
    }
  }

  // Inner class representing a row in the orders table
  public static class OrderTableRow {
    private String parentEmail;
    private String studentName;
    private String status;
    private int number;
    private String date;
    private String level;
    private String authCode;
    private String penaltyCode;
    private double totalPrice;

    public OrderTableRow(String parentEmail, String studentName, String status, int number, String date, String level,
        String authCode, String penaltyCode, double totalPrice) {
      this.parentEmail = parentEmail;
      this.studentName = studentName;
      this.status = status;
      this.number = number;
      this.date = date;
      this.level = level;
      this.authCode = authCode;
      this.penaltyCode = penaltyCode;
      this.totalPrice = totalPrice;
    }

    public String getParentEmail() {
      return parentEmail;
    }

    public String getStudentName() {
      return studentName;
    }

    public String getStatus() {
      return status;
    }

    public int getNumber() {
      return number;
    }

    public String getDate() {
      return date;
    }

    public String getLevel() {
      return level;
    }

    public String getAuthCode() {
      return authCode;
    }

    public String getPenaltyCode() {
      return penaltyCode;
    }

    public double getTotalPrice() {
      return totalPrice;
    }
  }

  // Inner class representing a row in the order items table
  public static class OrderItemsTableRow {
    private int quantity;
    private String item;
    private String gradeBundle;
    private double price;
    private String discount;

    public OrderItemsTableRow(int quantity, String item, String gradeBundle, double price, String discount) {
      this.quantity = quantity;
      this.item = item;
      this.gradeBundle = gradeBundle;
      this.price = price;
      this.discount = discount;
    }

    public int getQuantity() {
      return quantity;
    }

    public String getItem() {
      return item;
    }

    public String getGradeBundle() {
      return gradeBundle;
    }

    public double getPrice() {
      return price;
    }

    public String getDiscount() {
      return discount;
    }
  }

  // Inner class representing a row in the order bundles table
  public static class OrderBundlesTableRow {
    private int quantity;
    private String bundleName;
    private String gradeLevel;
    private String discount;

    public OrderBundlesTableRow(int quantity, String bundleName, String gradeLevel, String discount) {
      this.quantity = quantity;
      this.bundleName = bundleName;
      this.gradeLevel = gradeLevel;
      this.discount = discount;
    }

    public int getQuantity() {
      return quantity;
    }

    public String getBundleName() {
      return bundleName;
    }

    public String getGradeLevel() {
      return gradeLevel;
    }

    public String getDiscount() {
      return discount;
    }
  }
}
