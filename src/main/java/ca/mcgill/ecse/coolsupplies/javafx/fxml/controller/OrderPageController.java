package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.controller.*;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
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
  }

  // Shared between views

  @FXML
  void adminClicked(ActionEvent event) {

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

  }

  // New order view

  @FXML
  void continueClicked(ActionEvent event) {
    switchToItemEditor();
  }

  // View order view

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

}
