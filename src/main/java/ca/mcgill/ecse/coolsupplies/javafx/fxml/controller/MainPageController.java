package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet2Controller;

import ca.mcgill.ecse.coolsupplies.controller.TOStudent;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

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

    }
    @FXML
    public void editStudentsClicked(ActionEvent event) {

    }
    @FXML
    public void sortStudentsClicked(ActionEvent event) {

    }
    @FXML
    public void adminClicked(ActionEvent event) {

    }
    @FXML
    public void ordersClicked(ActionEvent event) {

    }
}