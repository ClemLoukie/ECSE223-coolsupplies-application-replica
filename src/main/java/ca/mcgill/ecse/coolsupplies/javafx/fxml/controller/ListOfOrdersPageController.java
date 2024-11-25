package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureOrderController;

import ca.mcgill.ecse.coolsupplies.controller.TOOrder;
import ca.mcgill.ecse.coolsupplies.javafx.fxml.controller.MainPageController.StudentTableRow;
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

public class ListOfOrdersPageController {

  @FXML // fx:id="adminButton"
  private Button adminButton; // Value injected by FXMLLoader

  @FXML // fx:id="authCodeColumn"
  private TableColumn<OrderTableRow, String> authCodeColumn; // Value injected by FXMLLoader

  @FXML // fx:id="dateColumn"
  private TableColumn<OrderTableRow, String> dateColumn; // Value injected by FXMLLoader

  @FXML // fx:id="levelColumn"
  private TableColumn<OrderTableRow, String> levelColumn; // Value injected by FXMLLoader

  @FXML // fx:id="manageOrdersButton"
  private Button manageOrdersButton; // Value injected by FXMLLoader

  @FXML // fx:id="numberColumn"
  private TableColumn<OrderTableRow, String> numberColumn; // Value injected by FXMLLoader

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

  @FXML // fx:id="sortOrdersButton"
  private Button sortOrdersButton; // Value injected by FXMLLoader

  @FXML // fx:id="statusColumn"
  private TableColumn<OrderTableRow, String> statusColumn; // Value injected by FXMLLoader

  @FXML // fx:id="studentNameColumn"
  private TableColumn<OrderTableRow, String> studentNameColumn; // Value injected by FXMLLoader

  @FXML // fx:id="totalPriceColumn"
  private TableColumn<OrderTableRow, String> totalPriceColumn; // Value injected by FXMLLoader

  @FXML
  public void initialize() {
    initializeListOfOrders();
    updateListOfOrders();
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

  // Method to update the list of orders table
  private void updateListOfOrders() {
    List<TOOrder> orders = CoolSuppliesFeatureOrderController.viewOrders();
    List<OrderTableRow> rows = orders.stream().map(order -> {
      return new OrderTableRow(order.getParentName(), order.getStudentName(), order.getStatus(),
          String.valueOf(order.getOrderNumber()), order.getDate().toString(), order.getLevel(),
          order.getAuthorizationCode(), order.getPenaltyAuthorizationCode(), String.valueOf(order.getTotalPrice()));
    }).toList();

    orderTableView.setItems(FXCollections.observableArrayList(rows));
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

  @FXML
  void sortOrdersClicked(ActionEvent event) {
    // Get the current orders in the table
    ObservableList<OrderTableRow> rows = orderTableView.getItems();

    // Sort the rows by increasing order number
    rows.sort((row1, row2) -> Integer.compare(Integer.parseInt(row1.getNumber()), Integer.parseInt(row2.getNumber())));

    // Set the sorted list back to the table
    orderTableView.setItems(FXCollections.observableArrayList(rows));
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
}
