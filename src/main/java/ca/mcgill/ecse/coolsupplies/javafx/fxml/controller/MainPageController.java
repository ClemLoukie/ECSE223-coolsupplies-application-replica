package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet2Controller;

import ca.mcgill.ecse.coolsupplies.controller.TOStudent;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

import java.util.List;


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



    @FXML
    public void initialize() {
        initializeStudentsTable();
        // Add listener to enable/disable Delete button
        studentsTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            deleteStudentsButton.setDisable(newSelection == null);
        });
    }

    private void initializeStudentsTable() {
        // Bind properties to the FXML-defined columns
        selectColumn.setCellValueFactory(new PropertyValueFactory<>("selectCheckBox"));
        studentNameColumn.setCellValueFactory(new PropertyValueFactory<>("studentName"));
    }



    // Event Listener for Grade Toggle Buttons
    @FXML
    public void grade1StudentsClicked(ActionEvent event) {
        updateStudentsTable("Grade 1");
    }

    @FXML
    public void grade2StudentsClicked(ActionEvent event) {
        updateStudentsTable("Grade 2");
    }

    @FXML
    public void grade3StudentsClicked(ActionEvent event) {
        updateStudentsTable("Grade 3");
    }

    @FXML
    public void grade4StudentsClicked(ActionEvent event) {
        updateStudentsTable("Grade 4");
    }

    @FXML
    public void grade5StudentsClicked(ActionEvent event) {
        updateStudentsTable("Grade 5");
    }

    @FXML
    public void grade6StudentsClicked(ActionEvent event) {
        updateStudentsTable("Grade 6");
    }

    @FXML
    public void grade7StudentsClicked(ActionEvent event) {
        updateStudentsTable("Grade 7");
    }

    @FXML
    public void grade8StudentsClicked(ActionEvent event) {
        updateStudentsTable("Grade 8");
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
        // Get selected row
        StudentTableRow selectedRow = studentsTableView.getSelectionModel().getSelectedItem();
        if (selectedRow == null) {
            ViewUtils.showError("Please select a student to delete.");
            return;
        }

        // Delete the student
        String result = CoolSuppliesFeatureSet2Controller.deleteStudent(selectedRow.getStudentName());
        if (result.isEmpty()) {
            ViewUtils.showSuccess("Student deleted successfully.");
            // Refresh the table after deletion
            studentsTableView.getItems().remove(selectedRow);
        } else {
            ViewUtils.showError(result);
        }
        // Create a TextInputDialog
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Delete Student");
        dialog.setHeaderText("Delete a Student");
        dialog.setContentText("Please enter the student's name:");

        // Show the dialog and capture the user input
        dialog.showAndWait().ifPresent(name -> {
            // Call the controller to delete the student
            String deleteResult = CoolSuppliesFeatureSet2Controller.deleteStudent(name);

            if (deleteResult.isEmpty()) {
                ViewUtils.showSuccess("Student deleted successfully.");
                // Refresh the table after deletion
                updateStudentsTable(getSelectedGradeLevel());
            } else {
                ViewUtils.showError(deleteResult);
            }
        });

    }
    private String getSelectedGradeLevel() {
        if (grade1StudentsButton.isSelected()) return "Grade 1";
        if (grade2StudentsButton.isSelected()) return "Grade 2";
        if (grade3StudentsButton.isSelected()) return "Grade 3";
        if (grade4StudentsButton.isSelected()) return "Grade 4";
        if (grade5StudentsButton.isSelected()) return "Grade 5";
        if (grade6StudentsButton.isSelected()) return "Grade 6";
        if (grade7StudentsButton.isSelected()) return "Grade 7";
        if (grade8StudentsButton.isSelected()) return "Grade 8";
        return null;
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

        // Create fields for input
        TextField nameField = new TextField();
        nameField.setPromptText("Enter student name");
        TextField gradeField = new TextField();
        gradeField.setPromptText("Enter grade level");

        VBox content = new VBox(new Label("Name:"), nameField, new Label("Grade Level:"), gradeField);
        content.setSpacing(10);
        dialog.getDialogPane().setContent(content);

        // Add buttons
        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelButtonType = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, cancelButtonType);

        // Process input
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                return new String[]{nameField.getText(), gradeField.getText()};
            }
            return null;
        });

        dialog.showAndWait().ifPresent(result -> {
            String name = result[0];
            String gradeLevel = result[1];
            String response = CoolSuppliesFeatureSet2Controller.addStudent(name, gradeLevel);

            if (response.isEmpty()) {
                ViewUtils.showSuccess("Student added successfully.");
                updateStudentsTable(getSelectedGradeLevel());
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

        // Create fields for input
        TextField currentNameField = new TextField();
        currentNameField.setPromptText("Enter current student name");
        TextField newNameField = new TextField();
        newNameField.setPromptText("Enter new name");
        TextField newGradeField = new TextField();
        newGradeField.setPromptText("Enter new grade level");

        VBox content = new VBox(
                new Label("Current Name:"), currentNameField,
                new Label("New Name:"), newNameField,
                new Label("New Grade Level:"), newGradeField
        );
        content.setSpacing(10);
        dialog.getDialogPane().setContent(content);

        // Add buttons
        ButtonType editButtonType = new ButtonType("Edit", ButtonBar.ButtonData.OK_DONE);
        ButtonType cancelButtonType = new ButtonType("Cancel", ButtonBar.ButtonData.CANCEL_CLOSE);
        dialog.getDialogPane().getButtonTypes().addAll(editButtonType, cancelButtonType);

        // Process input
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == editButtonType) {
                return new String[]{currentNameField.getText(), newNameField.getText(), newGradeField.getText()};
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
                updateStudentsTable(getSelectedGradeLevel());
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