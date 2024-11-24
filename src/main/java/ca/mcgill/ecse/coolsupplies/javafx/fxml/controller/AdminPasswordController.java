package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet1Controller;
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
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;

import java.io.IOException;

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
        String newPassword = passwordField.getText();
        String confirmPassword = passwordFieldConfirmation.getText();

        if (!newPassword.equals(confirmPassword)) {
            ViewUtils.showError("Password must match confirmation.");
            return;
        }

        String response = CoolSuppliesFeatureSet1Controller.updateAdmin(newPassword);

        if (response.isEmpty()) {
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
            ViewUtils.showError(response);
        }


    }

}
