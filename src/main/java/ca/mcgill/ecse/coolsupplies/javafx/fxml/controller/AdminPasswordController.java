package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureOrderController;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet1Controller;
import ca.mcgill.ecse.coolsupplies.controller.TOOrder;
import ca.mcgill.ecse.coolsupplies.javafx.fxml.controller.OrderPageController;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Parent;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;

import java.io.IOException;
import java.util.List;

import static ca.mcgill.ecse.coolsupplies.ViewUtils.showError;

public class AdminPasswordController {
    public Button backClickedButton;
    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField passwordFieldConfirmation;

    @FXML
    private TextField passwordVisibleField1;

    @FXML
    private TextField passwordVisibleField2;

    @FXML
    private Button confirmChange;

    @FXML
    private Button toggleVisibility1;

    @FXML
    private Button toggleVisibility2;
    @FXML
    private Button startSchoolYearButton;

    @FXML
    public void initialize() {
        // Add a KeyTyped handler directly
        passwordField.setOnKeyTyped(event -> {
            if (event.getCharacter().equals("\b")) { // Detect backspace
                String currentText = passwordField.getText();
                if (currentText != null && !currentText.isEmpty()) {
                    // Remove the last character
                    passwordField.setText(currentText.substring(0, currentText.length() - 1));
                    // Move the caret to the end
                    passwordField.positionCaret(currentText.length() - 1);
                }
                event.consume(); // Prevent default backspace behavior
            }
        });

        passwordFieldConfirmation.setOnKeyTyped(event -> {
            if (event.getCharacter().equals("\b")) { // Detect backspace
                String currentText = passwordFieldConfirmation.getText();
                if (currentText != null && !currentText.isEmpty()) {
                    // Remove the last character
                    passwordFieldConfirmation.setText(currentText.substring(0, currentText.length() - 1));
                    // Move the caret to the end
                    passwordFieldConfirmation.positionCaret(currentText.length() - 1);
                }
                event.consume(); // Prevent default backspace behavior
            }
        });

        passwordVisibleField1.setOnKeyTyped(event -> {
            if (event.getCharacter().equals("\b")) { // Detect backspace
                String currentText = passwordVisibleField1.getText();
                if (currentText != null && !currentText.isEmpty()) {
                    // Remove the last character
                    passwordVisibleField1.setText(currentText.substring(0, currentText.length() - 1));
                    // Move the caret to the end
                    passwordVisibleField1.positionCaret(currentText.length() - 1);
                }
                event.consume(); // Prevent default backspace behavior
            }
        });

        passwordVisibleField2.setOnKeyTyped(event -> {
            if (event.getCharacter().equals("\b")) { // Detect backspace
                String currentText = passwordVisibleField2.getText();
                if (currentText != null && !currentText.isEmpty()) {
                    // Remove the last character
                    passwordVisibleField2.setText(currentText.substring(0, currentText.length() - 1));
                    // Move the caret to the end
                    passwordVisibleField2.positionCaret(currentText.length() - 1);
                }
                event.consume(); // Prevent default backspace behavior
            }
        });
    }


    private String getPasswordFieldText() {
        return passwordField.isVisible() ? passwordField.getText() : passwordVisibleField1.getText();
    }

    private String getPasswordConfirmationFieldText() {
        return passwordFieldConfirmation.isVisible() ? passwordFieldConfirmation.getText() : passwordVisibleField2.getText();
    }



    @FXML
    private void togglePasswordVisibility1(ActionEvent event) {
        if (passwordField.isVisible()) {
            passwordVisibleField1.setText(passwordField.getText());
            passwordVisibleField1.setVisible(true);
            passwordField.setVisible(false);
            toggleVisibility1.setText("🙈");
        } else {
            passwordField.setText(passwordVisibleField1.getText());
            passwordField.setVisible(true);
            passwordVisibleField1.setVisible(false);
            toggleVisibility1.setText("👁");
        }
    }

    @FXML
    private void togglePasswordVisibility2(ActionEvent event) {
        if (passwordFieldConfirmation.isVisible()) {
            // Show the password in plain text
            passwordVisibleField2.setText(passwordFieldConfirmation.getText());
            passwordVisibleField2.setVisible(true);
            passwordFieldConfirmation.setVisible(false);
            toggleVisibility2.setText("🙈"); // Change icon to indicate hidden state
        } else {
            // Hide the password and switch back to the password field
            passwordFieldConfirmation.setText(passwordVisibleField2.getText());
            passwordFieldConfirmation.setVisible(true);
            passwordVisibleField2.setVisible(false);
            toggleVisibility2.setText("👁"); // Change icon to indicate visible state
        }
    }


    @FXML
    private void backClicked(ActionEvent event) {
        try {
            // Load the main page FXML
            passwordField.clear(); // Clear the field

            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/MainPage.fxml"));

            // Set the new scene
            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) confirmChange.getScene().getWindow(); // Get the current stage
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
    private void confirmChange(ActionEvent event) { //Confirm the passwords

        String newPassword = getPasswordFieldText();
        String confirmPassword = getPasswordConfirmationFieldText();

        System.out.println("Password entered: " + getPasswordFieldText());
        System.out.println("Password entered: " + getPasswordConfirmationFieldText());



        if (!newPassword.equals(confirmPassword)) {
            showError("Password must match confirmation.");
            return;
        }

        String response = CoolSuppliesFeatureSet1Controller.updateAdmin(newPassword);

        if (response.isEmpty()) {
            passwordField.clear();
            try {
                // Load the main page FXML
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/MainPage.fxml"));

                // Set the new scene
                Scene scene = new Scene(loader.load());
                Stage stage = (Stage) confirmChange.getScene().getWindow(); // Get the current stage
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
            ViewUtils.showSuccess("Admin password updated successfully.");
        } else {
            showError(response);
        }


    }
    @FXML
    public void startSchoolYearClicked(ActionEvent event) {
        System.out.println("Start School Year button clicked.");

        // Get the list of orders from the controller
        List<TOOrder> orders = CoolSuppliesFeatureOrderController.viewOrders();

        boolean allProcessed = true;

        // Loop through each order and call startSchoolYear() using the feature controller
        for (TOOrder order : orders) {
            int orderNumber = order.getOrderNumber();  // Get order number for each order

            try {
                // Call startSchoolYear() method from the feature controller for each order
                String resultMessage = CoolSuppliesFeatureOrderController.startSchoolYear(orderNumber);

                if (resultMessage.isEmpty()) {
                    System.out.println("Order " + orderNumber + " processed successfully.");
                } else {
                    allProcessed = false;
                    System.out.println("Order " + orderNumber + " could not be processed: " + resultMessage);
                }
            } catch (Exception e) {
                allProcessed = false;
                System.out.println("Error processing order " + order.getOrderNumber() + ": " + e.getMessage());
            }
        }

        // You don't need to call save if persistence is already handled in startSchoolYear() method.
        if (allProcessed) {
            showMessage("School year started and orders processed successfully.");
        } else {
            showError("Some orders could not be processed.");
        }
    }
    private void showMessage(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

}
