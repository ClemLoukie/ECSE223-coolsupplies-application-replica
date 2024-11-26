package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.controller.*;
import ca.mcgill.ecse.coolsupplies.javafx.fxml.controller.ListOfOrdersPageController.OrderTableRow;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.IOException;

import java.io.IOException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class OrderPageController {

  // Shared between views
  @FXML
  private Button adminButton;
  @FXML
  private Button ordersButton;
  @FXML
  private Button returnHomeButton;
  // Persistent sidebar
  @FXML
  private ChoiceBox<String> parentBox;
  @FXML
  private VBox ordersVBox;
  @FXML
  private ToggleGroup toggleGroup1;
  @FXML
  private ToggleButton newOrderToggleButton;

  // Order management welcome view
  @FXML
  private VBox orderManagementMenuVBox;
  @FXML
  private Button goBackViewOrdersButton;

  // New order view
  @FXML
  private VBox newOrderVBox;
  @FXML
  private ChoiceBox<String> studentBox;
  @FXML
  private ChoiceBox<String> purchaseLevelBox;
  @FXML
  private Button continueButton;

  // View order view
  @FXML
  private VBox viewOrderVBox;
  @FXML
  private Button cancelOrderButton;
  @FXML
  private Button payOrPickupOrderButton;
  @FXML
  private Button updateStudentAndPurchaseLevelButton;
  @FXML
  private Button editOrderItemsButton;
  @FXML // fx:id="authCodeColumn"
  private TableColumn<OrderPageController.OrderTableRow, String> authCodeColumn; // Value injected by FXMLLoader

  @FXML // fx:id="dateColumn"
  private TableColumn<OrderPageController.OrderTableRow, String> dateColumn; // Value injected by FXMLLoader

  @FXML // fx:id="levelColumn"
  private TableColumn<OrderPageController.OrderTableRow, String> levelColumn; // Value injected by FXMLLoader

  @FXML // fx:id="numberColumn"
  private TableColumn<OrderPageController.OrderTableRow, String> numberColumn; // Value injected by FXMLLoader

  @FXML // fx:id="orderTableView"
  private TableView<OrderPageController.OrderTableRow> orderTableView; // Value injected by FXMLLoader

  @FXML // fx:id="parentEmailColumn"
  private TableColumn<OrderPageController.OrderTableRow, String> parentEmailColumn; // Value injected by FXMLLoader

  @FXML // fx:id="penaltyCodeColumn"
  private TableColumn<OrderPageController.OrderTableRow, String> penaltyCodeColumn; // Value injected by FXMLLoader

  @FXML // fx:id="statusColumn"
  private TableColumn<OrderPageController.OrderTableRow, String> statusColumn; // Value injected by FXMLLoader

  @FXML // fx:id="studentNameColumn"
  private TableColumn<OrderPageController.OrderTableRow, String> studentNameColumn; // Value injected by FXMLLoader

  @FXML // fx:id="totalPriceColumn"
  private TableColumn<OrderPageController.OrderTableRow, String> totalPriceColumn; // Value injected by FXMLLoader

  // Update student and purchase level view
  @FXML
  private VBox updateStudentAndPurchaseLevelVBox;
  @FXML
  private ToggleGroup toggleGroup2;
  @FXML
  private RadioButton mandatoryRadioButton;
  @FXML
  private RadioButton optionalRadioButton;
  @FXML
  private RadioButton recommendedRadioButton;
  @FXML
  private ChoiceBox<String> studentBox1;
  @FXML
  private Button cancelPurchaseLevelButton;
  @FXML
  private Button savePurchaseLevelButton;

  // Edit order items view
  @FXML
  private VBox editOrderItemsVBox;
  @FXML
  private Button cancelEditOrderItemsButton;
  @FXML
  private Button saveOrderItemsButton;

  private VBox currentView;
  private TOParent parentSelected;
  private TOOrder orderSelected;
  private String newOrderStudentSelected;
  private String newOrderPurchaseLevel;

  @FXML // fx:id="addItemToOrderButton"
  private Button addItemToOrderButton; // Value injected by FXMLLoader

  @FXML // fx:id="editItemInOrderButton"
  private Button editItemInOrderButton; // Value injected by FXMLLoader

  @FXML // fx:id="deleteItemFromOrderButton"
  private Button deleteItemFromOrderButton; // Value injected by FXMLLoader

  @FXML // fx:id="orderItemsTableView"
  private TableView<OrderItemsTableRow> orderItemsTableView; // Value injected by FXMLLoader

  @FXML // fx:id="selectColumn"
  private TableColumn<OrderItemsTableRow, CheckBox> selectColumn; // Value injected by FXMLLoader

  @FXML // fx:id="quantityColumn"
  private TableColumn<OrderItemsTableRow, Integer> quantityColumn; // Value injected by FXMLLoader

  @FXML // fx:id="itemColumn"
  private TableColumn<OrderItemsTableRow, String> itemColumn; // Value injected by FXMLLoader

  @FXML // fx:id="gradeBundleColumn"
  private TableColumn<OrderItemsTableRow, String> gradeBundleColumn; // Value injected by FXMLLoader

  @FXML // fx:id="priceColumn"
  private TableColumn<OrderItemsTableRow, Double> priceColumn; // Value injected by FXMLLoader

  @FXML // fx:id="discountColumn"
  private TableColumn<OrderItemsTableRow, Double> discountColumn; // Value injected by FXMLLoader

  @FXML
  public void initialize() {
    newOrderVBox.setVisible(false);
    viewOrderVBox.setVisible(false);
    updateStudentAndPurchaseLevelVBox.setVisible(false);
    editOrderItemsVBox.setVisible(false);
    orderManagementMenuVBox.setVisible(true);
    currentView = orderManagementMenuVBox;
    orderSelected = null;
    parentBox.setOnAction(action -> {
      parentSelected = CoolSuppliesFeatureSet1Controller.getParent(parentBox.getValue());
      updateOrderButtons();
    });
    toggleGroup1.selectedToggleProperty().addListener(new ChangeListener<Toggle>() {
      @Override
      public void changed(ObservableValue<? extends Toggle> observable, Toggle oldToggle, Toggle newToggle) {
        // Check if no order is selected
        if (newToggle == null) {
          currentView = orderManagementMenuVBox;
        }
      }
    });
    updateParentBox();
    updateOrderButtons();
    initializeOrderTable();
  }

  // Shared between views

  @FXML
  public void adminClicked(ActionEvent event) {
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
  public void ordersClicked(ActionEvent event) {
    // Go back to view orders page
    try {
      // Load the ListOfOrdersPage.fxml
      FXMLLoader loader = new FXMLLoader(
          getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/pages/ListOfOrdersPage.fxml"));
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

  // Persistent sidebar

  private void updateParentBox() {
    parentBox.getItems().clear();

    List<TOParent> allParents = CoolSuppliesFeatureSet1Controller.getParents();
    ObservableList<String> boxItems = FXCollections.observableArrayList();

    for (TOParent parent : allParents) {
      boxItems.add(parent.getEmail());
    }

    parentBox.setItems(boxItems);
  }

  private void updateOrderButtons() {
    ordersVBox.getChildren().clear();

    if (parentSelected == null) {
      return;
    }

    String parentEmail = parentSelected.getEmail();
    List<TOOrder> allOrders = CoolSuppliesFeatureOrderController.viewOrders();

    for (TOOrder order : allOrders) {
      if (order.getParentName().equals(parentEmail)) {
        ToggleButton buttonToAdd = new ToggleButton(
            String.format("Order #%d (%s)", order.getOrderNumber(), order.getStudentName()));
        buttonToAdd.setOnAction(action -> switchToOrder(order));
        ordersVBox.getChildren().add(buttonToAdd);
      }
    }
  }

  private void switchToOrder(TOOrder order) {
    orderSelected = order;

    currentView.setVisible(false);
    viewOrderVBox.setVisible(true);
    currentView = viewOrderVBox;
  }

  @FXML
  void newOrderPressed(ActionEvent event) {
    orderSelected = null;
    continueButton.setDisable(true);

    // Set up choice boxes
    updateStudentBox(studentBox);
    purchaseLevelBox.setItems(FXCollections.observableArrayList("Mandatory", "Recommended", "Optional"));

    // Enable continue button once both boxes selected
    studentBox.setOnAction(action -> {
      if (purchaseLevelBox.getValue().equals(""))
        continueButton.setDisable(false);
    });
    purchaseLevelBox.setOnAction(action -> {
      if (studentBox.getValue().equals(""))
        continueButton.setDisable(false);
    });

    currentView.setVisible(false);
    newOrderVBox.setVisible(true);
    currentView = newOrderVBox;
  }

  private void updateStudentBox(ChoiceBox<String> box) {
    box.getItems().clear();

    if (parentSelected == null) {
      return;
    }

    List<TOStudent> studentsOfParent = CoolSuppliesFeatureSet6Controller.getStudentsOfParent(parentSelected.getEmail());
    ObservableList<String> boxItems = FXCollections.observableArrayList();

    for (TOStudent student : studentsOfParent) {
      boxItems.add(student.getName());
    }

    box.setItems(boxItems);
  }

  // Welcome view

  @FXML
  void goBackViewOrdersClicked(ActionEvent event) {
    // Go back to view orders page
    try {
      // Load the ListOfOrdersPage.fxml
      FXMLLoader loader = new FXMLLoader(
          getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/pages/ListOfOrdersPage.fxml"));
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

  // New order view

  @FXML
  void continueClicked(ActionEvent event) {
    switchToItemEditor();
  }

  // View order view

  private void initializeOrderTable() {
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

    // Add columns to the TableView
    orderTableView.getColumns().addAll(parentEmailColumn, studentNameColumn, statusColumn, numberColumn, dateColumn,
        levelColumn, authCodeColumn, penaltyCodeColumn, totalPriceColumn);
  }

  private void updateOrderTable(TOOrder order) {
    // Clear the existing items in the table
    orderTableView.getItems().clear();

    // Create a new OrderRow with the order details
    OrderTableRow orderRow = new OrderTableRow(order.getParentName(), order.getStudentName(), order.getStatus(),
        Integer.toString(order.getOrderNumber()), order.getDate(), order.getLevel(), order.getAuthorizationCode(),
        order.getPenaltyAuthorizationCode(), Double.toString(order.getTotalPrice()));

    // Add the new order to the table
    ObservableList<OrderTableRow> data = FXCollections.observableArrayList(orderRow);
    orderTableView.setItems(data);
  }

  // Inner class representing a row in the orders table
  public static class OrderTableRow {
    private String parentEmail;
    private String studentName;
    private String status;
    private String number;
    private String date;
    private String level;
    private String authCode;
    private String penaltyCode;
    private String totalPrice;

    public OrderTableRow(String parentEmail, String studentName, String status, String number, String date,
        String level, String authCode, String penaltyCode, String totalPrice) {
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

    public String getNumber() {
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

    public String getTotalPrice() {
      return totalPrice;
    }
  }

  @FXML
  void cancelOrderClicked(ActionEvent event) {

  }

  @FXML
  void payOrPickupOrderClicked(ActionEvent event) {

  }

  @FXML
  void updateStudentAndPurchaseLevelClicked(ActionEvent event) {
    String level = orderSelected.getLevel();

    if (level.equals("Mandatory")) {
      mandatoryRadioButton.setSelected(true);
    } else if (level.equals("Recommended")) {
      recommendedRadioButton.setSelected(true);
    } else {
      optionalRadioButton.setSelected(true);
    }

    updateStudentBox(studentBox1);

    // Set the default value
    studentBox1.setValue(orderSelected.getStudentName());

    currentView.setVisible(false);
    updateStudentAndPurchaseLevelVBox.setVisible(true);
    currentView = updateStudentAndPurchaseLevelVBox;
  }

  @FXML
  void editOrderItemsClicked(ActionEvent event) {
    switchToItemEditor();
  }

  @FXML
  void saveOrderItemsClicked(ActionEvent event) {

  }

  @FXML
  void cancelEditOrderItemsClicked(ActionEvent event) {

  }

  // Update purchase level view

  @FXML
  void cancelStudentAndPurchaseLevelClicked(ActionEvent event) {
    switchBackToViewOrder();
  }

  @FXML
  void saveStudentAndPurchaseLevelClicked(ActionEvent event) {

    if (orderSelected == null) {
      return;
    }

    CoolSuppliesFeatureOrderController.updateOrder(orderSelected.getOrderNumber(), purchaseLevelBox.getValue(),
        studentBox1.getValue());
    switchBackToViewOrder();
  }

  @FXML
  void updatePurchaseLevelClicked(ActionEvent event) {

  }

  private void switchBackToViewOrder() {
    currentView.setVisible(false);
    viewOrderVBox.setVisible(true);
    currentView = viewOrderVBox;
  }

  // Edit order items view

  private void initializeOrderItemsTable() {
    // Bind properties to the FXML-defined columns
    selectColumn.setCellValueFactory(new PropertyValueFactory<>("selectCheckBox"));
    quantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
    itemColumn.setCellValueFactory(new PropertyValueFactory<>("item"));
    gradeBundleColumn.setCellValueFactory(new PropertyValueFactory<>("gradeBundle"));
    priceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
    discountColumn.setCellValueFactory(new PropertyValueFactory<>("discount"));
  }

  private void updateListOfOrders() {
    List<TOOrderItems> orderItems = CoolSuppliesFeatureOrderController.viewOrder(orderSelected.getOrderNumber())
        .getOrderItems();
    List<OrderItemsTableRow> rows = orderItems.stream().map(orderItem -> {
      return new OrderItemsTableRow(new CheckBox(), Integer.parseInt(orderItem.getQuantity()), orderItem.getItemName(),
          orderItem.getGradeBundleName(), Double.parseDouble(orderItem.getPrice()),
          Double.parseDouble(orderItem.getDiscount()));
    }).toList();

    orderItemsTableView.setItems(FXCollections.observableArrayList(rows));
  }

  @FXML
  void addItemToOrderClicked(ActionEvent event) {

  }

  @FXML
  void editItemInOrderClicked(ActionEvent event) {

  }

  @FXML
  void deleteItemFromOrderClicked(ActionEvent event) {

  }

  private void handleCancelEditOrderItems(VBox previousView) {
    currentView.setVisible(false);
    previousView.setVisible(true);
    currentView = previousView;
  }

  private void handleSaveOrderItems(boolean isNewOrder) {
    if (isNewOrder) {
      int newOrderNumber = 1234;
      CoolSuppliesFeatureSet6Controller.startOrder(newOrderNumber, Date.valueOf(LocalDate.now()), newOrderPurchaseLevel,
          parentSelected.getEmail(), newOrderStudentSelected);
    }

    currentView.setVisible(false);
    orderManagementMenuVBox.setVisible(true);
    currentView = orderManagementMenuVBox;
  }

  private void switchToItemEditor() {
    if (currentView == newOrderVBox) {
      cancelEditOrderItemsButton.setText("← Go back");
      // do something
    } else {
      cancelEditOrderItemsButton.setText("Cancel");
      // do something else
    }
    // Set up cancel and save button event listeners on editOrderItems page
    cancelEditOrderItemsButton.setOnAction(action -> handleCancelEditOrderItems(currentView));
    saveOrderItemsButton.setOnAction(action -> handleSaveOrderItems(currentView == newOrderVBox));

    // Switch to editOrderItemsView
    currentView.setVisible(false);
    editOrderItemsVBox.setVisible(true);
    currentView = editOrderItemsVBox;
  }

  // Inner class representing a row in the orders table
  public static class OrderItemsTableRow {
    private CheckBox selectCheckBox;
    private int quantity;
    private String item;
    private String gradeBundle;
    private double price;
    private double discount;
    private boolean isSelected;

    public OrderItemsTableRow(CheckBox selectCheckBox, int quantity, String item, String gradeBundle, double price,
        double discount) {
      this.selectCheckBox = selectCheckBox;
      this.quantity = quantity;
      this.item = item;
      this.gradeBundle = gradeBundle;
      this.price = price;
      this.discount = discount;

      // Add listener to checkbox to update selection when the checkbox is checked or
      // unchecked
      selectCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
        setSelected(newValue); // Update the row's selection state
      });

      // Initialize selection state
      setSelected(selectCheckBox.isSelected());
    }

    public CheckBox getSelectCheckBox() {
      return selectCheckBox;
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

    public double getDiscount() {
      return discount;
    }

    public boolean isSelected() {
      return isSelected;
    }

    // Update the selection status of the row
    private void setSelected(boolean selected) {
      this.isSelected = selected;
    }
  }

}
