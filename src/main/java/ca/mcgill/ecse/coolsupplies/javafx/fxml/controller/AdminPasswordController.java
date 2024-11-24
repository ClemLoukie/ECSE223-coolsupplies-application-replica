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
    @FXML
    private PasswordField passwordField;

    @FXML
    private PasswordField passwordFieldConfirmation;

    @FXML
    private TextField textField1;

    @FXML
    private TextField textField2;

    @FXML
    private Button confirmChange;

    @FXML
    private Button toggleVisibility1;

    @FXML
    private Button toggleVisibility2;

    @FXML
    private void togglePasswordVisibility1(ActionEvent event) {
        if (passwordField.isVisible()) {
            textField1.setText(passwordField.getText());
            textField1.setVisible(true);
            passwordField.setVisible(false);
            toggleVisibility1.setText("🙈");
        } else {
            passwordField.setText(textField1.getText());
            passwordField.setVisible(true);
            textField1.setVisible(false);
            toggleVisibility1.setText("👁");
        }
    }

    @FXML
    private void togglePasswordVisibility2(ActionEvent event) {
        if (passwordFieldConfirmation.isVisible()) {
            textField2.setText(passwordFieldConfirmation.getText());
            textField2.setVisible(true);
            passwordFieldConfirmation.setVisible(false);
            toggleVisibility2.setText("🙈");
        } else {
            passwordFieldConfirmation.setText(textField2.getText());
            passwordFieldConfirmation.setVisible(true);
            textField2.setVisible(false);
            toggleVisibility2.setText("👁");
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

        if (newPassword == null || newPassword.isEmpty() || confirmPassword == null || confirmPassword.isEmpty()) {
            ViewUtils.showError("Both password fields must be filled.");
            return;
        }

        if (!newPassword.equals(confirmPassword)) {
            ViewUtils.showError("Password must match confirmation.");
            return;
        }

        String response = CoolSuppliesFeatureSet1Controller.updateAdmin(newPassword);

        if (response.isEmpty()) {
            ViewUtils.showSuccess("Admin password updated successfully.");
        } else {
            ViewUtils.showError(response);
        }
    }



}
