package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Parent;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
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
            // Load the main page FXML
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/MainPage.fxml"));
    
            // Set the new scene
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) getStartedButton.getScene().getWindow(); // Get the current stage
            stage.setScene(scene);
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

        // Validate email uniqueness
        if (findParentByEmail(email) != null) {
            showError("Registration Failed", "The email must be unique.");
            return;
        }

        // Validate email format (example checks)
        if (!isValidEmail(email)) {
            showError("Registration Failed", "The email must be well-formed.");
            return;
        }

        // Validate phone number (must be 7 digits)
        int phoneNumber = 0;
        if (!phoneNumberText.isEmpty()) {
            try {
                phoneNumber = Integer.parseInt(phoneNumberText);
                if (String.valueOf(phoneNumber).length() != 7) {
                    showError("Registration Failed", "The phone number must be seven digits.");
                    return;
                }
            } catch (NumberFormatException e) {
                showError("Registration Failed", "Please enter a valid 7-digit phone number.");
                return;
            }
        }

        // Create new parent if all validations pass
        String result = createParent(email, password, name, phoneNumber);
        if (!result.isEmpty()) {
            // If there is an error, show an alert
            showError("Registration Failed", result);
        } else {
            // If successful, transition to the main page (or another view)
            showSuccess("Registration Successful", "Your account has been created successfully!");

            // Load the main page (replace with your actual main page FXML)
            try {
                FXMLLoader loader = new FXMLLoader( getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/MainPage.fxml"));
                javafx.scene.Parent listOfParentsPage = loader.load();

                // Get the current stage
                Stage stage = (Stage) getStartedButton.getScene().getWindow(); //(Stage) ((Node) event.getSource()).getScene().getWindow();

                // Set the new scene
                stage.setScene(new Scene(listOfParentsPage));
                stage.show();


            } catch (IOException e) {
                e.printStackTrace();
                showError("Error", "Unable to load the main page.");
            }
        }
    }

    // Helper method to find a parent by email
    private Parent findParentByEmail(String email) {
        CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
        for (Parent parent : coolSupplies.getParents()) {
            if (parent.getEmail().equals(email)) {
                return parent;
            }
        }
        return null;  // No parent found with the email
    }

    // Helper method to validate email format (basic validation for demonstration)
    private boolean isValidEmail(String email) {
        // Check if email is properly formatted and not empty
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        // Check for '@' symbol and valid domain (example: gmail.com)
        return email.contains("@gmail.com") && !email.contains(" ");
    }

    // Helper method to create a new parent
    private String createParent(String email, String password, String name, int phoneNumber) {
        CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();

        // Check if the email is the admin email
        if (email.equals("admin@cool.ca")) {
            return "The email must not be admin@cool.ca.";
        }

        // Check if password is empty
        if (password == null || password.trim().isEmpty()) {
            return "The password must not be empty.";
        }

        // Check if name is empty
        if (name == null || name.trim().isEmpty()) {
            return "The name must not be empty.";
        }

        // Add the parent to the system
        try {
            Parent newParent = new Parent(email, password, name, phoneNumber, coolSupplies);
            coolSupplies.addParent(newParent);
            CoolSuppliesPersistence.save();
        } catch (RuntimeException e) {
            return e.getMessage();
        }
        return ""; // Return an empty string if everything is successful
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
