package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet2Controller;

import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;

import ca.mcgill.ecse.coolsupplies.controller.TOGrade;
import ca.mcgill.ecse.coolsupplies.controller.TOStudent;
import ca.mcgill.ecse.coolsupplies.model.Grade;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;


public class MainPageController {

    @FXML private TextField searchTextField;
    @FXML private TableView<StudentTableRow> studentsTableView;
    @FXML private TableColumn<StudentTableRow, CheckBox> selectColumn;
    @FXML private TableColumn<StudentTableRow, String> studentNameColumn;


    @FXML private ToggleButton grade1StudentsButton;
    @FXML private ToggleButton grade2StudentsButton;
    @FXML private ToggleButton grade3StudentsButton;
    @FXML private ToggleButton grade4StudentsButton;
    @FXML private ToggleButton grade5StudentsButton;
    @FXML private ToggleButton grade6StudentsButton;
    @FXML private ToggleButton grade7StudentsButton;
    @FXML private ToggleButton grade8StudentsButton;

    @FXML private Button deleteStudentsButton;

    @FXML private VBox gradesVBox;

    @FXML
    public void initialize() {
        initializeStudentsTable();
        // Add listener to enable/disable Delete button
        studentsTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            deleteStudentsButton.setDisable(newSelection == null);
        });
        updateGradeButtons(); // Populate grade buttons when the page loads
    }

    private void initializeStudentsTable() {
        // Bind properties to the FXML-defined columns
        selectColumn.setCellValueFactory(new PropertyValueFactory<>("selectCheckBox"));
        studentNameColumn.setCellValueFactory(new PropertyValueFactory<>("studentName"));
    }



    // Method to update the students table based on the selected grade
    private void updateStudentsTable(String gradeLevel) {
        List<TOStudent> students = CoolSuppliesFeatureSet2Controller.getStudents();
        List<StudentTableRow> rows = students.stream()
                .filter(student -> student.getGradeLevel().equals(gradeLevel)) // Use getGradeLevel() here
                .map(student -> {
                    return new StudentTableRow(new CheckBox(), student.getName());
                })
                .toList();

        studentsTableView.setItems(FXCollections.observableArrayList(rows));
    }


    // Event Listener for Delete Button
    @FXML
    public void deleteStudentsClicked(ActionEvent event) {
        // Check if a grade is selected
        if (selectedGradeLevel == null) {
            ViewUtils.showError("Please select a grade to view students.");
            return;
        }

        // Try to get the name from the selected table row
        StudentTableRow selectedRow = studentsTableView.getSelectionModel().getSelectedItem();
        String studentNameToDelete = null;

        if (selectedRow != null) {
            // If a table row is selected, use the student's name
            studentNameToDelete = selectedRow.getStudentName();
        } else {
            // If no row is selected, prompt the user for the name
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Delete Student");
            dialog.setHeaderText("Delete a Student");
            dialog.setContentText("Please enter the student's name:");

            // Apply yellow background to the entire dialog pane
            dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

            // Get the input from the dialog
            studentNameToDelete = dialog.showAndWait().orElse(null);

            // Validate the input
            if (studentNameToDelete != null) {
                studentNameToDelete = studentNameToDelete.trim();
            }
        }

        // Proceed only if a valid name is provided
        if (studentNameToDelete != null && !studentNameToDelete.isEmpty()) {
            // Attempt to delete the student
            String result = CoolSuppliesFeatureSet2Controller.deleteStudent(studentNameToDelete);

            if (result.isEmpty()) {
                ViewUtils.showSuccess("Student deleted successfully.");
                // Refresh the table for the specific grade level
                updateStudentsTable(selectedGradeLevel);
            } else {
                ViewUtils.showError(result);
            }
        } else {
            ViewUtils.showError("No student name was provided or selected.");
        }
    }





    public void updateGradeButtons() {
        gradesVBox.getChildren().clear(); // Clear existing grade buttons

        // Get the list of grades available from the model (no need to modify the feature controller)
        List<TOGrade> grades = getGradesFromModel();

        // Dynamically create and add a ToggleButton for each grade
        for (TOGrade grade : grades) {
            ToggleButton gradeButton = new ToggleButton(grade.getLevel());
            gradeButton.setOnAction(this::handleGradeButtonClick); // Handle button click

            // Optionally add an image to the button
            Image image = new Image(getClass().getResource("../pictures/apple.png").toExternalForm());
            ImageView imageView = new ImageView(image); // Adjust image path if necessary
            imageView.setFitHeight(24);
            imageView.setFitWidth(24);
            gradeButton.setGraphic(imageView);

            // Add the grade button to the VBox
            gradesVBox.getChildren().add(gradeButton);
        }
    }

    private String selectedGradeLevel = null; // Variable to track selected grade

    // Event handler for when a grade button is clicked
    private void handleGradeButtonClick(ActionEvent event) {
        ToggleButton button = (ToggleButton) event.getSource();
        selectedGradeLevel = button.getText(); // Store the selected grade
        updateStudentsTable(selectedGradeLevel); // Update the student table based on the selected grade
    }

    // This method fetches the list of grades from the model (the list is not static)
    public List<TOGrade> getGradesFromModel() {
        // Assuming you have a method to fetch grades from the model
        CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
        List<TOGrade> gradeList = new ArrayList<>();
        for (Grade grade : coolSupplies.getGrades()) {
            gradeList.add(new TOGrade(grade.getLevel()));
        }
        return gradeList;
    }




    // Inner class representing a row in the students table
    public static class StudentTableRow {
        private CheckBox selectCheckBox;
        private String studentName;

        public StudentTableRow(CheckBox selectCheckBox, String studentName) {
            this.selectCheckBox = selectCheckBox;
            this.studentName = studentName;
        }

        public CheckBox getSelectCheckBox() {
            return selectCheckBox;
        }

        public String getStudentName() {
            return studentName;

        }
    }
    @FXML
    public void addStudentsClicked(ActionEvent event) {
        // Create a custom dialog
        Dialog<String[]> dialog = new Dialog<>();
        dialog.setTitle("Add Student");
        dialog.setHeaderText("Add a New Student");

        // Apply yellow background to the entire dialog pane
        dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

        // Create fields for input
        TextField nameField = new TextField();
        nameField.setPromptText("Enter student name");

        // Create a ComboBox for grade selection
        ComboBox<String> gradeComboBox = new ComboBox<>();
        gradeComboBox.setPromptText("Select grade level");

        // Populate ComboBox with available grades
        List<TOGrade> grades = getGradesFromModel();
        for (TOGrade grade : grades) {
            gradeComboBox.getItems().add(grade.getLevel());
        }

        // Create labels with bold text
        Label nameLabel = new Label("Name:");
        nameLabel.setStyle("-fx-font-weight: bold;"); // Make "Name" label bold
        Label gradeLabel = new Label("Grade Level:");
        gradeLabel.setStyle("-fx-font-weight: bold;"); // Make "Grade Level" label bold

        // Layout
        VBox content = new VBox(nameLabel, nameField, gradeLabel, gradeComboBox);
        content.setSpacing(10);
        dialog.getDialogPane().setContent(content);

        // Add buttons
        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType);

        // Process input
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                String name = nameField.getText();
                String gradeLevel = gradeComboBox.getValue(); // Retrieve selected grade
                if (name == null || name.isEmpty() || gradeLevel == null || gradeLevel.isEmpty()) {
                    ViewUtils.showError("Name and grade level are required.");
                    return null;
                }
                return new String[]{name, gradeLevel};
            }
            return null;
        });

        dialog.showAndWait().ifPresent(result -> {
            String name = result[0];
            String gradeLevel = result[1];
            String response = CoolSuppliesFeatureSet2Controller.addStudent(name, gradeLevel);

            if (response.isEmpty()) {
                ViewUtils.showSuccess("Student added successfully.");
                updateStudentsTable(selectedGradeLevel);
            } else {
                ViewUtils.showError(response);
            }
        });
    }



    @FXML
    public void editStudentsClicked(ActionEvent event) {
        // Create a custom dialog
        Dialog<String[]> dialog = new Dialog<>();
        dialog.setTitle("Edit Student");
        dialog.setHeaderText("Edit an Existing Student");

        // Apply yellow background to the entire dialog pane
        dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

        // Create fields for input
        TextField currentNameField = new TextField();
        currentNameField.setPromptText("Enter current student name");
        TextField newNameField = new TextField();
        newNameField.setPromptText("Enter new name");

        // Create a ComboBox for grade selection
        ComboBox<String> gradeComboBox = new ComboBox<>();
        gradeComboBox.setPromptText("Select new grade level");

        // Populate ComboBox with available grades
        List<TOGrade> grades = getGradesFromModel();
        for (TOGrade grade : grades) {
            gradeComboBox.getItems().add(grade.getLevel());
        }

        // Create labels
        Label currentNameLabel = new Label("Current Name:");
        currentNameLabel.setStyle("-fx-font-weight: bold;");
        Label newNameLabel = new Label("New Name:");
        newNameLabel.setStyle("-fx-font-weight: bold;");
        Label gradeLabel = new Label("New Grade Level:");
        gradeLabel.setStyle("-fx-font-weight: bold;");

        // Layout
        VBox content = new VBox(
                currentNameLabel, currentNameField,
                newNameLabel, newNameField,
                gradeLabel, gradeComboBox
        );
        content.setSpacing(10);
        dialog.getDialogPane().setContent(content);

        // Add buttons
        ButtonType editButtonType = new ButtonType("Edit", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(editButtonType);

        // Process input
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == editButtonType) {
                String currentName = currentNameField.getText();
                String newName = newNameField.getText();
                String newGradeLevel = gradeComboBox.getValue(); // Retrieve selected grade

                if (currentName == null || currentName.isEmpty() ||
                        newName == null || newName.isEmpty() ||
                        newGradeLevel == null || newGradeLevel.isEmpty()) {
                    ViewUtils.showError("All fields are required.");
                    return null;
                }
                return new String[]{currentName, newName, newGradeLevel};
            }
            return null;
        });

        dialog.showAndWait().ifPresent(result -> {
            String currentName = result[0];
            String newName = result[1];
            String newGradeLevel = result[2];
            String response = CoolSuppliesFeatureSet2Controller.updateStudent(currentName, newName, newGradeLevel);

            if (response.isEmpty()) {
                ViewUtils.showSuccess("Student updated successfully.");
                updateStudentsTable(selectedGradeLevel);
            } else {
                ViewUtils.showError(response);
            }
        });
    }


    @FXML
    public void sortStudentsClicked(ActionEvent event) {
        // Get the current items in the table
        ObservableList<StudentTableRow> rows = studentsTableView.getItems();

        // Sort the rows alphabetically by student name
        rows.sort((row1, row2) -> row1.getStudentName().compareToIgnoreCase(row2.getStudentName()));

        // Set the sorted list back to the table
        studentsTableView.setItems(FXCollections.observableArrayList(rows));
    }

    @FXML
    public void adminClicked(ActionEvent event) {

    }
    @FXML
    public void ordersClicked(ActionEvent event) {

    }
}