package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Parent;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet1Controller;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;

import java.io.IOException;

public class RegisterParentController {

  @FXML
  private Button backClickedButton;

  @FXML
  private AnchorPane rootPane;

  @FXML
  private TextField emailField;

  @FXML
  private PasswordField passwordField;

  @FXML
  private TextField nameField;

  @FXML
  private TextField phoneField;

  @FXML
  private Button getStartedButton;

  @FXML
  void initialize() {
    // Initialize method if needed (for additional setup)
  }

  @FXML
  void backClicked(ActionEvent event) {
    try {
      FXMLLoader loader = new FXMLLoader(
          getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/MainPage.fxml"));
      javafx.scene.Parent mainPage = loader.load();

      // Get the controller and update the view
      MainPageController mainController = loader.getController();
      mainController.updateParentsTable(); // Refresh the parent table
      mainController.selectParentsTab(); // Select the Parents tab

      mainController.goToParentsTab(); // Navigate to the Parents tab

      // Get the current stage
      Stage stage = (Stage) getStartedButton.getScene().getWindow();

      // Set the new scene
      stage.setScene(new Scene(mainPage));
      stage.show();
    } catch (IOException e) {
      // Show an alert if loading fails
      Alert alert = new Alert(AlertType.ERROR);
      alert.setTitle("Error");
      alert.setHeaderText("Could not load main page");
      alert.setContentText("An error occurred while trying to load the main page: " + e.getMessage());
      alert.showAndWait();
    }
  }

  @FXML
  private void handleGetStartedAction(ActionEvent event) {
    // Get input from the fields
    String email = emailField.getText();
    String password = passwordField.getText();
    String name = nameField.getText();
    String phoneNumberText = phoneField.getText();

    // Ensure all fields are filled in
    if (email.isEmpty() || password.isEmpty() || name.isEmpty()) {
      showError("Registration Failed", "Please fill in all required fields.");
      return;
    }

    int phoneNumber = 0;
    if (!phoneNumberText.isEmpty()) {
      try {
        phoneNumber = Integer.parseInt(phoneNumberText);
      } catch (NumberFormatException e) {
        showError("Registration Failed", "Please enter a valid 7-digit phone number.");
        return;
      }
    }

    // Create new parent if all validations pass
    String result = CoolSuppliesFeatureSet1Controller.addParent(email, password, name, phoneNumber);
    if (!result.isEmpty()) {
      // If there is an error, show an alert
      showError("Registration Failed", result);
    } else {
      // If successful, transition to the main page (or another view)
      // showSuccess("Registration Successful", "Your account has been created
      // successfully!");
      // Load the main page (replace with your actual main page FXML)
      try {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/MainPage.fxml"));
        javafx.scene.Parent mainPage = loader.load();

        // Get the controller and update the view
        MainPageController mainController = loader.getController();
        mainController.updateParentsTable(); // Refresh the parent table
        mainController.selectParentsTab(); // Select the Parents tab

        // Get the current stage
        Stage stage = (Stage) getStartedButton.getScene().getWindow();

        // Set the new scene
        stage.setScene(new Scene(mainPage));
        stage.show();
      } catch (IOException e) {
        e.printStackTrace();
        showError("Error", "Unable to load the main page.");
      }
    }
  }

  // Helper method to show an error alert
  private void showError(String title, String message) {
    Alert alert = new Alert(AlertType.ERROR);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }

  // Helper method to show a success alert
  private void showSuccess(String title, String message) {
    Alert alert = new Alert(AlertType.INFORMATION);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }
}
