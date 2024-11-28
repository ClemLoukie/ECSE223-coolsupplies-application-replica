package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.controller.*;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.util.Pair;
import javafx.scene.Node;
import java.io.IOException;
import java.text.ParseException;
import java.util.Optional;

import java.sql.Date;
import java.time.LocalDate;
import java.text.SimpleDateFormat;


import java.util.List;
import java.util.ArrayList;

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
  private TextField newOrderNumberField;
  @FXML
  private TextField newOrderDateField;
  @FXML
  private ChoiceBox<String> studentBox;
  @FXML
  private ChoiceBox<String> purchaseLevelBox;
  @FXML
  private Button saveNewOrderButton;

  // View order view
  @FXML
  private VBox viewOrderVBox;
  @FXML
  private Button cancelOrderButton;
  @FXML
  private Button pickUpOrderButton;
  @FXML
  private Button payForOrderButton;
  @FXML
  private Button payPenaltyForOrderButton;


  @FXML
  private Button updateStudentAndPurchaseLevelButton;
  @FXML
  private Button editOrderItemsButton;
  @FXML // fx:id="viewAuthCodeColumn"
  private TableColumn<OrderTableRow, String> viewAuthCodeColumn; // Value injected by FXMLLoader

  @FXML // fx:id="viewDateColumn"
  private TableColumn<OrderTableRow, String> viewDateColumn; // Value injected by FXMLLoader

  @FXML // fx:id="viewLevelColumn"
  private TableColumn<OrderTableRow, String> viewLevelColumn; // Value injected by FXMLLoader

  @FXML // fx:id="viewNumberColumn"
  private TableColumn<OrderTableRow, Integer> viewNumberColumn; // Value injected by FXMLLoader

  @FXML // fx:id="viewOrderTableView"
  private TableView<OrderTableRow> viewOrderTableView; // Value injected by FXMLLoader

  @FXML // fx:id="viewParentEmailColumn"
  private TableColumn<OrderTableRow, String> viewParentEmailColumn; // Value injected by FXMLLoader

  @FXML // fx:id="viewPenaltyCodeColumn"
  private TableColumn<OrderTableRow, String> viewPenaltyCodeColumn; // Value injected by FXMLLoader

  @FXML // fx:id="viewStatusColumn"
  private TableColumn<OrderTableRow, String> viewStatusColumn; // Value injected by FXMLLoader

  @FXML // fx:id="viewStudentNameColumn"
  private TableColumn<OrderTableRow, String> viewStudentNameColumn; // Value injected by FXMLLoader

  @FXML // fx:id="viewTotalPriceColumn"
  private TableColumn<OrderTableRow, Double> viewTotalPriceColumn; // Value injected by FXMLLoader

  @FXML
  private TableColumn<viewOrderItemsTableRow, String> orderGradeBundleColumn;

  @FXML
  private TableColumn<viewOrderItemsTableRow, String> orderItemColumn;

  @FXML
  private TableColumn<viewOrderItemsTableRow, Double> itemDiscountColumn;

  @FXML
  private TableColumn<viewOrderItemsTableRow, Double> itemPriceColumn;

  @FXML
  private TableColumn<viewOrderItemsTableRow, Integer> itemQuantityColumn;

  @FXML
  private TableView<viewOrderItemsTableRow> viewOrderItemsTableView;


  @FXML // fx:id="bundleDiscountColumn"
  private TableColumn<OrderBundlesTableRow, String> bundleDiscountColumn; // Value injected by FXMLLoader

  @FXML // fx:id="bundleGradeLevelColumn"
  private TableColumn<OrderBundlesTableRow, String> bundleGradeLevelColumn; // Value injected by FXMLLoader

  @FXML // fx:id="bundleNameColumn"
  private TableColumn<OrderBundlesTableRow, String> bundleNameColumn; // Value injected by FXMLLoader

  @FXML // fx:id="bundleQuantityColumn"
  private TableColumn<OrderBundlesTableRow, Integer> bundleQuantityColumn; // Value injected by FXMLLoader
  @FXML // fx:id="orderBundlesTableView"
  private TableView<OrderBundlesTableRow> viewOrderBundlesTableView; // Value injected by FXMLLoader


  // Update student and purchase level view
  @FXML
  private VBox updateStudentAndPurchaseLevelVBox;
  @FXML
  private ToggleGroup toggleGroup2;
  @FXML
  private RadioButton mandatoryRadioButton;
  @FXML
  private RadioButton recommendedRadioButton;
  @FXML
  private RadioButton optionalRadioButton;
  @FXML
  private ChoiceBox<String> studentBox1;
  @FXML
  private Button cancelPurchaseLevelButton;
  @FXML
  private Button saveStudentAndPurchaseLevelButton;

  // Edit order items view
  @FXML
  private VBox editOrderItemsVBox;

  @FXML
  private Button saveOrderItemsButton;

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

  private VBox currentView;
  private TOParent parentSelected;
  private TOOrder orderSelected;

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
      newOrderToggleButton.setDisable(false);
    });
    updateParentBox();
    initializeOrderTable();
    initializeViewOrderItemsTable();
    initializeOrderItemsTable();
    initializeListOfOrderBundles();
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
      ViewUtils.showError("Unable to load the Homepage.");
    }
  }

  private void switchView(VBox newView) {
    currentView.setVisible(false);
    newView.setVisible(true);
    currentView = newView;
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
        buttonToAdd.setOnAction(action -> {
          // Switch if toggled on
          if (order == orderSelected) {
            currentView.setVisible(false);
            orderManagementMenuVBox.setVisible(true);
            currentView = orderManagementMenuVBox;
            orderSelected = null;
          } else {
            switchToOrder(order);
          }
        });
//        buttonToAdd.setMaxWidth(MAX_VALUE);
        buttonToAdd.setToggleGroup(toggleGroup1);
        ordersVBox.getChildren().add(buttonToAdd);
      }
    }
  }

  private void switchToOrder(TOOrder order) {
    orderSelected = order;

    updateOrderTable();
    updateListOfOrderItemsView();
    updateListOfOrderBundles(orderSelected.getOrderNumber());

    switchView(viewOrderVBox);
  }

  @FXML
  void newOrderToggled(ActionEvent event) {
    orderSelected = null;
    if (toggleGroup1.getSelectedToggle() != newOrderToggleButton) {
      switchView(orderManagementMenuVBox);
    } else {
      saveNewOrderButton.setDisable(true);

      // Set up choice boxes
      updateStudentBox(studentBox);
      purchaseLevelBox.setItems(FXCollections.observableArrayList("Mandatory", "Recommended", "Optional"));

      // Enable saveNewOrder button once both boxes selected
      studentBox.setOnAction(action -> {
        validateStudentAndPurchaseLevelInput();
      });
      purchaseLevelBox.setOnAction(action -> {
        validateStudentAndPurchaseLevelInput();
      });

      switchView(newOrderVBox);
    }
  }

  private void validateStudentAndPurchaseLevelInput() {
    boolean inputInvalid = purchaseLevelBox.getSelectionModel().getSelectedItem() == null
        || purchaseLevelBox.getSelectionModel().getSelectedItem().isBlank()
        || studentBox.getSelectionModel().getSelectedItem() == null
        || studentBox.getSelectionModel().getSelectedItem().isBlank();
    saveNewOrderButton.setDisable(inputInvalid);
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
  void saveNewOrderClicked(ActionEvent event) {
    String result;
    try {
      SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
      java.util.Date utilDate = dateFormat.parse(newOrderDateField.getText());
      result = CoolSuppliesFeatureSet6Controller.startOrder(Integer.parseInt(newOrderNumberField.getText()),
              new Date(utilDate.getTime()), purchaseLevelBox.getSelectionModel().getSelectedItem(),
          parentSelected.getEmail(), studentBox.getSelectionModel().getSelectedItem());
    } catch (NumberFormatException e) {
      result = "Invalid order number";
    } catch (ParseException e) {
      result = "Invalid Date";
    }
      if (result.isEmpty()) {
      updateOrderButtons();
      switchView(orderManagementMenuVBox);
      orderSelected = null;
    } else {
      showError(result);
    }
  }

  // View order view

  private void initializeOrderTable() {
    // Bind properties to the FXML-defined columns
    viewParentEmailColumn.setCellValueFactory(new PropertyValueFactory<>("parentEmail"));
    viewStudentNameColumn.setCellValueFactory(new PropertyValueFactory<>("studentName"));
    viewStatusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
    viewNumberColumn.setCellValueFactory(new PropertyValueFactory<>("number"));
    viewDateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
    viewLevelColumn.setCellValueFactory(new PropertyValueFactory<>("level"));
    viewAuthCodeColumn.setCellValueFactory(new PropertyValueFactory<>("authCode"));
    viewPenaltyCodeColumn.setCellValueFactory(new PropertyValueFactory<>("penaltyCode"));
    viewTotalPriceColumn.setCellValueFactory(new PropertyValueFactory<>("totalPrice"));
  }

  private void initializeViewOrderItemsTable() {
    // Bind properties to the FXML-defined columns
    itemQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
    orderItemColumn.setCellValueFactory(new PropertyValueFactory<>("item"));
    orderGradeBundleColumn.setCellValueFactory(new PropertyValueFactory<>("gradeBundle"));
    itemPriceColumn.setCellValueFactory(new PropertyValueFactory<>("price"));
    itemDiscountColumn.setCellValueFactory(new PropertyValueFactory<>("discount"));
  }

  private void updateListOfOrderItemsView() {
    List<TOOrderItems> orderItems = CoolSuppliesFeatureOrderController.viewOrder(orderSelected.getOrderNumber())
        .getOrderItems();
    List<viewOrderItemsTableRow> rows = orderItems.stream().map(orderItem -> {
      return new viewOrderItemsTableRow(Integer.parseInt(orderItem.getQuantity()), orderItem.getItemName(),
          orderItem.getGradeBundleName(), Double.parseDouble(orderItem.getPrice()), orderItem.getDiscount());
    }).toList();

    viewOrderItemsTableView.setItems(FXCollections.observableArrayList(rows));
  }

  private void updateOrderTable() {
    // Clear the existing items in the table
    viewOrderTableView.getItems().clear();

    TOOrder order = CoolSuppliesFeatureOrderController.viewOrder(orderSelected.getOrderNumber());

    // Create a new OrderRow with the order details
    OrderTableRow orderRow = new OrderTableRow(order.getParentName(), order.getStudentName(), order.getStatus(),
        order.getOrderNumber(), order.getDate(), order.getLevel(), order.getAuthorizationCode(),
        order.getPenaltyAuthorizationCode(), order.getTotalPrice());

    // Add the new order to the table
    viewOrderTableView.setItems(FXCollections.observableArrayList(orderRow));

    if (order.getStatus().equals("Prepared")){
      pickUpOrderButton.setDisable(false); // Enable button if Paid and No Penalty or Penalty Paid
    } else {
      pickUpOrderButton.setDisable(true); // Disable button if order is not in a valid state
    }
    if (order.getStatus().equals("Penalized")){
      payPenaltyForOrderButton.setDisable(false); // Enable button if Paid and No Penalty or Penalty Paid
    } else {
      payPenaltyForOrderButton.setDisable(true); // Disable button if order is not in a valid state
    }
    if (order.getStatus().equals("Started")){
      payForOrderButton.setDisable(false); // Enable button if Paid and No Penalty or Penalty Paid
    } else {
      payForOrderButton.setDisable(true); // Disable button if order is not in a valid state
    }
    if (order.getStatus().equals("Started")){
      editOrderItemsButton.setDisable(false); // Enable button if Paid and No Penalty or Penalty Paid
    } else {
      editOrderItemsButton.setDisable(true); // Disable button if order is not in a valid state
    }
    if (order.getStatus().equals("Started") || order.getStatus().equals("Paid")) {
      cancelOrderButton.setDisable(false); // Enable button if Paid and No Penalty or Penalty Paid
    } else {
      cancelOrderButton.setDisable(true); // Disable button if order is not in a valid state
    }
    if (order.getStatus().equals("Started")){
      updateStudentAndPurchaseLevelButton.setDisable(false); // Enable button if Paid and No Penalty or Penalty Paid
    } else {
      updateStudentAndPurchaseLevelButton.setDisable(true); // Disable button if order is not in a valid state
    }

    // Disable horizontal scroll bar in table
    ScrollBar horizontalScrollBar = (ScrollBar) viewOrderTableView.lookup(".scroll-bar:horizontal");
    horizontalScrollBar.setMinWidth(0);
    horizontalScrollBar.setPrefWidth(0);
    horizontalScrollBar.setMaxWidth(0);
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

  @FXML
  void cancelOrderClicked(ActionEvent event) {
    if (orderSelected == null) {
      showError("No order is selected. Please select an order to cancel.");
      return;
    }
    
    String resultMessage = CoolSuppliesFeatureOrderController.cancelOrder(orderSelected.getOrderNumber());

    if (resultMessage.isEmpty()) {
      orderSelected = null;
      toggleGroup1.selectToggle(null);
      updateOrderButtons();
      switchView(orderManagementMenuVBox);
    } else {
      showError(resultMessage);
    }
  }


  @FXML
  public void pickUpOrderClicked(ActionEvent event) {
    if (orderSelected == null) {
      showError("No order is selected. Please select an order to pick up.");
      return;
    }
    
    String resultMessage = CoolSuppliesFeatureOrderController.pickupOrder(orderSelected.getOrderNumber());

    if (resultMessage.isEmpty()) {
      showMessage("Order picked up successfully!");
      updateOrderTable();
    } else {
      showError(resultMessage);
    }
  }

  @FXML
  public void payForOrderClicked(ActionEvent event) {
    if (orderSelected == null) {
      showError("No order is selected. Please select an order to pay.");
      return;
    }

    Dialog<String> dialog = new Dialog<>();
    dialog.setTitle("Pay for Order");
    dialog.setHeaderText("Enter the authorization code to pay for the selected order.");

    ButtonType payButtonType = new ButtonType("Pay", ButtonBar.ButtonData.OK_DONE);
    dialog.getDialogPane().getButtonTypes().addAll(payButtonType, ButtonType.CANCEL);

    TextField authorizationCodeField = new TextField();
    authorizationCodeField.setPromptText("Authorization Code");

    GridPane grid = new GridPane();
    grid.setHgap(10);
    grid.setVgap(10);
    grid.setPadding(new Insets(20, 150, 10, 10));

    grid.add(new Label("Authorization Code:"), 0, 0);
    grid.add(authorizationCodeField, 1, 0);

    dialog.getDialogPane().setContent(grid);

    dialog.setResultConverter(dialogButton -> {
      if (dialogButton == payButtonType) {
        return authorizationCodeField.getText();
      }
      return null;
    });

    Optional<String> result = dialog.showAndWait();

    result.ifPresent(authorizationCode -> {
      String resultMessage = CoolSuppliesFeatureOrderController.payForOrder(orderSelected.getOrderNumber(),
          authorizationCode);
      if (resultMessage.isEmpty()) {
        showMessage("Order paid successfully!");
      } else {
        showError(resultMessage);
      }
    });
    updateOrderTable();
  }
  
  @FXML
  public void payPenaltyForOrderClicked(ActionEvent event) {
    if (orderSelected == null) {
      showError("No order is selected. Please select an order to pay the penalty for.");
      return;
    }

    Dialog<Pair<String, String>> dialog = new Dialog<>();
    dialog.setTitle("Pay Penalty for Order");
    dialog.setHeaderText("Enter the penalty code and authorization code to pay the penalty for the selected order.");

    ButtonType payButtonType = new ButtonType("Pay Penalty", ButtonBar.ButtonData.OK_DONE);
    dialog.getDialogPane().getButtonTypes().addAll(payButtonType, ButtonType.CANCEL);

    TextField penaltyCodeField = new TextField();
    penaltyCodeField.setPromptText("Penalty Code");

    TextField authorizationCodeField = new TextField();
    authorizationCodeField.setPromptText("Authorization Code");

    GridPane grid = new GridPane();
    grid.setHgap(10);
    grid.setVgap(10);
    grid.setPadding(new Insets(20, 150, 10, 10));

    grid.add(new Label("Penalty Code:"), 0, 0);
    grid.add(penaltyCodeField, 1, 0);
    grid.add(new Label("Authorization Code:"), 0, 1);
    grid.add(authorizationCodeField, 1, 1);

    dialog.getDialogPane().setContent(grid);

    dialog.setResultConverter(dialogButton -> {
      if (dialogButton == payButtonType) {
        return new Pair<>(penaltyCodeField.getText(), authorizationCodeField.getText());
      }
      return null;
    });

    Optional<Pair<String, String>> result = dialog.showAndWait();

    result.ifPresent(orderDetails -> {
      String penaltyCode = orderDetails.getKey();
      String authorizationCode = orderDetails.getValue();

      String resultMessage = CoolSuppliesFeatureOrderController.payPenaltyForOrder(orderSelected.getOrderNumber(),
          penaltyCode, authorizationCode);

      if (resultMessage.isEmpty()) {
        showMessage("Penalty paid successfully!");
      } else {
        showError(resultMessage);
      }
    });

    updateOrderTable();
  }

  private void showMessage(String message) {
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setTitle("Success");
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }

  private void showError(String message) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Error");
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }

  @FXML
  void updateStudentAndPurchaseLevelClicked(ActionEvent event) {
    String level = orderSelected.getLevel();

    if (level.equals("Mandatory")) {
      toggleGroup2.selectToggle(mandatoryRadioButton);
    } else if (level.equals("Recommended")) {
      toggleGroup2.selectToggle(recommendedRadioButton);
    } else {
      toggleGroup2.selectToggle(optionalRadioButton);
    }

    updateStudentBox(studentBox1);

    studentBox1.getSelectionModel().select(orderSelected.getStudentName());
    // Set the default value
    studentBox1.setValue(orderSelected.getStudentName());

    saveStudentAndPurchaseLevelButton.setOnAction(action -> saveStudentAndPurchaseLevelClicked());

    switchView(updateStudentAndPurchaseLevelVBox);
  }

  @FXML
  void editOrderItemsClicked(ActionEvent event) {
    switchToItemEditor();
  }

  // Update purchase level view

  @FXML
  void cancelStudentAndPurchaseLevelClicked(ActionEvent event) {
    switchView(viewOrderVBox);
  }

  void saveStudentAndPurchaseLevelClicked() {

    if (orderSelected == null) {
      return;
    }

    String purchaseLevel;

    if (toggleGroup2.getToggles().get(0).isSelected()) {
      purchaseLevel = "Mandatory";
    } else if (toggleGroup2.getToggles().get(1).isSelected()) {
      purchaseLevel = "Recommended";
    } else {
      purchaseLevel = "Optional";
    }
    
    String resultMessage = CoolSuppliesFeatureOrderController.updateOrder(orderSelected.getOrderNumber(), purchaseLevel,
        studentBox1.getValue());

    if (!resultMessage.isEmpty()) {
      showError(resultMessage);
    } 
    
    orderSelected = CoolSuppliesFeatureOrderController.viewOrder(orderSelected.getOrderNumber());
    switchView(viewOrderVBox);
    updateOrderButtons();
    updateOrderTable();
    updateListOfOrderItemsView();
    updateListOfOrderBundles(orderSelected.getOrderNumber());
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

  private void updateListOfOrderItems() {
    List<TOOrderItems> orderItems = CoolSuppliesFeatureOrderController.viewOrder(orderSelected.getOrderNumber())
        .getOrderItems();
    List<OrderItemsTableRow> rows = orderItems.stream().map(orderItem -> {
      return new OrderItemsTableRow(new CheckBox(), Integer.parseInt(orderItem.getQuantity()), orderItem.getItemName(),
          orderItem.getGradeBundleName(), Double.parseDouble(orderItem.getPrice()), orderItem.getDiscount());
    }).toList();

    orderItemsTableView.setItems(FXCollections.observableArrayList(rows));
  }

  @FXML
  void addItemToOrderClicked(ActionEvent event) {
    // Create a custom dialog
    Dialog<String[]> dialog = new Dialog<>();
    dialog.setTitle("Add Item or Bundle to Order");
    dialog.setHeaderText("Add an Item or Bundle to Order " + orderSelected.getOrderNumber());

    // Apply yellow background to the entire dialog pane
    dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

    // Create fields for input
    TextField nameField = new TextField();
    nameField.setPromptText("Enter item or bundle name");

    // Create fields for input
    TextField quantityField = new TextField();
    quantityField.setPromptText("Enter item or bundle quantity");

    // Create labels with bold text
    Label nameLabel = new Label("Item or Bundle Name:");
    nameLabel.setStyle("-fx-font-weight: bold;"); // Make "Item Name" label bold
    Label quantityLabel = new Label("Quantity:");
    quantityLabel.setStyle("-fx-font-weight: bold;"); // Make "Quantity" label bold

    // Layout
    VBox content = new VBox(nameLabel, nameField, quantityLabel, quantityField);
    content.setSpacing(10);
    dialog.getDialogPane().setContent(content);

    // Add buttons
    ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
    dialog.getDialogPane().getButtonTypes().addAll(addButtonType);

    // Process input
    dialog.setResultConverter(dialogButton -> {
      if (dialogButton == addButtonType) {
        String name = nameField.getText();
        String quantityText = quantityField.getText();

        if (name == null || name.isEmpty() || quantityText == null || quantityText.isEmpty()) {
          ViewUtils.showError("Item or Bundle Name and Quantity are required.");
          return null;
        }

        try {
          Integer.parseInt(quantityText); // Validate quantity
        } catch (NumberFormatException e) {
          ViewUtils.showError("Quantity must be a valid integer.");
          return null;
        }

        return new String[] { name, quantityText };
      }
      return null;
    });

    dialog.showAndWait().ifPresent(result -> {
      String name = result[0];
      Integer quantity = Integer.parseInt(result[1]);

      String response = CoolSuppliesFeatureOrderController.addItemToOrder(orderSelected.getOrderNumber(), name,
          quantity);

      if (response.isEmpty()) {
        ViewUtils.showSuccess(
            "Item or Bundle " + name + " added successfully to order " + orderSelected.getOrderNumber() + ".");
        updateListOfOrderItems();
        updateListOfOrderBundles(orderSelected.getOrderNumber());
      } else {
        ViewUtils.showError(response);
      }
    });
  }

  @FXML
  void editItemInOrderClicked(ActionEvent event) {
    // Create a custom dialog
    Dialog<String[]> dialog = new Dialog<>();
    dialog.setTitle("Edit Item or Bundle in Order");
    dialog.setHeaderText("Edit an Existing Item or Bundle in Order " + orderSelected.getOrderNumber());

    // Apply yellow background to the entire dialog pane
    dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

    // Create fields for input
    TextField currentNameField = new TextField();
    currentNameField.setPromptText("Enter current item or bundle name");
    TextField newQuantityField = new TextField();
    newQuantityField.setPromptText("Enter new quantity");

    // Create labels
    Label currentNameLabel = new Label("Current Item or Bundle Name:");
    currentNameLabel.setStyle("-fx-font-weight: bold;");
    Label quantityLabel = new Label("New Quantity:");
    quantityLabel.setStyle("-fx-font-weight: bold;");

    // Layout
    VBox content = new VBox(currentNameLabel, currentNameField, quantityLabel, newQuantityField);
    content.setSpacing(10);
    dialog.getDialogPane().setContent(content);

    // Add buttons
    ButtonType editButtonType = new ButtonType("Edit", ButtonBar.ButtonData.OK_DONE);
    dialog.getDialogPane().getButtonTypes().addAll(editButtonType);

    // Process input
    dialog.setResultConverter(dialogButton -> {
      if (dialogButton == editButtonType) {
        String currentName = currentNameField.getText();
        String newQuantityText = newQuantityField.getText();

        // Validate input
        if (currentName == null || currentName.isEmpty() || newQuantityText == null || newQuantityText.isEmpty()) {
          ViewUtils.showError("Existing Item or Bundle Name and New Quantity are required.");
          return null;
        }

        try {
          Integer.parseInt(newQuantityText); // Validate quantity
        } catch (NumberFormatException e) {
          ViewUtils.showError("Quantity must be a valid integer.");
          return null;
        }

        return new String[] { currentName, newQuantityText };
      }
      return null;
    });

    dialog.showAndWait().ifPresent(result -> {
      String currentName = result[0];
      int newQuantity = Integer.parseInt(result[1]);

      String response = CoolSuppliesFeatureOrderController.updateQuantityOfItemInOrder(currentName, newQuantity,
          orderSelected.getOrderNumber());

      if (response.isEmpty()) {
        ViewUtils.showSuccess(
            "Item or Bundle " + currentName + " updated successfully in order " + orderSelected.getOrderNumber() + ".");
        updateListOfOrderItems();
      } else {
        ViewUtils.showError(response);
      }
    });
  }

  @FXML
  void deleteItemFromOrderClicked(ActionEvent event) {
    // Try to get the list of selected rows (where checkboxes are ticked)
    ObservableList<OrderItemsTableRow> selectedRows = FXCollections.observableArrayList();

    // Loop through the items in the table view and add the selected rows to the
    // ObservableList
    for (OrderItemsTableRow row : orderItemsTableView.getItems()) {
      if (row.isSelected()) {
        selectedRows.add(row);
      }
    }

    // If no row is selected via checkbox, show a dialog to manually enter an item
    // name
    if (selectedRows.isEmpty()) {
      TextInputDialog dialog = new TextInputDialog();
      dialog.setTitle("Delete Item or Bundle from Order");
      dialog.setHeaderText("Delete an Item or Bundle from Order " + orderSelected.getOrderNumber());
      dialog.setContentText("Please enter the item or bundle name:");

      // Apply yellow background to the entire dialog pane
      dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

      String itemToDelete = dialog.showAndWait().orElse(null);
      if (itemToDelete != null && !itemToDelete.trim().isEmpty()) {
        // Proceed with deleting the item by name
        String result = CoolSuppliesFeatureOrderController.deleteItemFromOrder(itemToDelete.trim(),
            orderSelected.getOrderNumber());
        if (result.isEmpty()) {
          ViewUtils.showSuccess("Item or Bundle " + itemToDelete + " deleted successfully from order "
              + orderSelected.getOrderNumber() + ".");
          updateListOfOrderItems();
        } else {
          ViewUtils.showError(result);
        }
      } else {
        ViewUtils.showError("No item or bundle name was provided.");
      }
    } else {
      // If rows are selected via checkbox, proceed to delete selected items
      ArrayList<String> bundlesSelected = new ArrayList<>();
      for (OrderItemsTableRow selectedRow : selectedRows) {
        boolean proceedWithDeletion = false;
        boolean deletingBundle = false;
        String itemToDelete = null;

        if (selectedRow.getGradeBundle() != null && !bundlesSelected.contains(selectedRow.getGradeBundle())) {
          itemToDelete = selectedRow.getGradeBundle();
          deletingBundle = true;
          proceedWithDeletion = true;
        } else if (selectedRow.getGradeBundle() != null && bundlesSelected.contains(selectedRow.getGradeBundle())) {
          proceedWithDeletion = false;
        } else {
          itemToDelete = selectedRow.getItem();
          proceedWithDeletion = true;
        }

        if (proceedWithDeletion) {
          String result = CoolSuppliesFeatureOrderController.deleteItemFromOrder(itemToDelete,
              orderSelected.getOrderNumber());
          ;

          if (result.isEmpty()) {
            if (deletingBundle) {
              bundlesSelected.add(itemToDelete);
            }
            ViewUtils.showSuccess("Item or Bundle " + itemToDelete + " deleted successfully from order "
                + orderSelected.getOrderNumber() + ".");
          } else {
            ViewUtils.showError("Error deleting " + itemToDelete + ": " + result);
          }
        }
      }

      // Refresh the table after deletion
      updateListOfOrderItems();
    }
  }

  @FXML
  void saveOrderItemsClicked(ActionEvent event) {
    switchView(viewOrderVBox);
    updateOrderTable();
    updateListOfOrderItemsView();
    updateListOfOrderBundles(orderSelected.getOrderNumber());
  }

  private void handleSaveOrderItems() {
    switchView(viewOrderVBox);
    updateOrderTable();
    updateListOfOrderItemsView();
    updateListOfOrderBundles(orderSelected.getOrderNumber());
  }

  private void switchToItemEditor() {
    // Set up save button event listener on editOrderItems page
    saveOrderItemsButton.setOnAction(action -> handleSaveOrderItems());

    // Switch to editOrderItemsView
    switchView(editOrderItemsVBox);

    updateListOfOrderItems();
  }

  // Inner class representing a row in the orders table
  public static class OrderItemsTableRow {
    private CheckBox selectCheckBox;
    private int quantity;
    private String item;
    private String gradeBundle;
    private double price;
    private String discount;
    private boolean isSelected;

    public OrderItemsTableRow(CheckBox selectCheckBox, int quantity, String item, String gradeBundle, double price,
        String discount) {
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

    public String getDiscount() {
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

  public static class viewOrderItemsTableRow {
    private int quantity;
    private String item;
    private String gradeBundle;
    private double price;
    private String discount;

    public viewOrderItemsTableRow(int quantity, String item, String gradeBundle, double price, String discount) {
      this.quantity = quantity;
      this.item = item;
      this.gradeBundle = gradeBundle;
      this.price = price;
      this.discount = discount;
    };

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

  private void initializeListOfOrderBundles() {
    // Bind properties to the FXML-defined columns
    bundleQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity"));
    bundleNameColumn.setCellValueFactory(new PropertyValueFactory<>("bundleName"));
    bundleGradeLevelColumn.setCellValueFactory(new PropertyValueFactory<>("gradeLevel"));
    bundleDiscountColumn.setCellValueFactory(new PropertyValueFactory<>("discount"));
  }

  private void updateListOfOrderBundles(int orderNumber) {
    // NOT IMPLEMENTED YET
    List<TOOrderItems> orderItems = CoolSuppliesFeatureOrderController.viewOrderBundles(orderNumber);
    List<OrderBundlesTableRow> rows = orderItems.stream().map(orderItem -> {
      return new OrderBundlesTableRow(Integer.parseInt(orderItem.getQuantity()), orderItem.getItemName(),
              orderItem.getGradeBundleName(), orderItem.getDiscount());
    }).toList();

    viewOrderBundlesTableView.setItems(FXCollections.observableArrayList(rows));
  }

}

