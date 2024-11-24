package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet2Controller;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet7Controller;

import ca.mcgill.ecse.coolsupplies.controller.TOGrade;
import ca.mcgill.ecse.coolsupplies.controller.TOStudent;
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

import java.util.List;

public class MainPageController {

  @FXML
  private TextField searchTextField;
  @FXML
  private TableView<StudentTableRow> studentsTableView;
  @FXML
  private TableColumn<StudentTableRow, CheckBox> selectColumn;
  @FXML
  private TableColumn<StudentTableRow, String> studentNameColumn;

  @FXML
  private ToggleButton grade1StudentsButton;
  @FXML
  private ToggleButton grade2StudentsButton;
  @FXML
  private ToggleButton grade3StudentsButton;
  @FXML
  private ToggleButton grade4StudentsButton;
  @FXML
  private ToggleButton grade5StudentsButton;
  @FXML
  private ToggleButton grade6StudentsButton;
  @FXML
  private ToggleButton grade7StudentsButton;
  @FXML
  private ToggleButton grade8StudentsButton;

  @FXML // fx:id="GridPane"
  private GridPane gridPane; // Value injected by FXMLLoader

  @FXML // fx:id="AllItemsTab"
  private Tab AllItemsTab; // Value injected by FXMLLoader

  @FXML // fx:id="BundlesTab"
  private Tab BundlesTab; // Value injected by FXMLLoader

  @FXML // fx:id="GradesTab"
  private Tab GradesTab; // Value injected by FXMLLoader

  @FXML // fx:id="ParentsTab"
  private Tab ParentsTab; // Value injected by FXMLLoader

  @FXML // fx:id="StudentTab"
  private Tab StudentTab; // Value injected by FXMLLoader

  @FXML // fx:id="addGradeButton"
  private Button addGradeButton; // Value injected by FXMLLoader

  @FXML // fx:id="addStudentsButton"
  private Button addStudentsButton; // Value injected by FXMLLoader

  @FXML // fx:id="adminButton"
  private Button adminButton; // Value injected by FXMLLoader

  @FXML // fx:id="deleteStudentsButton"
  private Button deleteStudentsButton; // Value injected by FXMLLoader

  @FXML // fx:id="deleteStudentsButton1"
  private Button deleteStudentsButton1; // Value injected by FXMLLoader

  @FXML // fx:id="editStudentsButton"
  private Button editStudentsButton; // Value injected by FXMLLoader

  @FXML // fx:id="editStudentsButton1"
  private Button editStudentsButton1; // Value injected by FXMLLoader

  @FXML // fx:id="gradesVBox"
  private VBox gradesVBox; // Value injected by FXMLLoader

  @FXML // fx:id="ordersButton"
  private Button ordersButton; // Value injected by FXMLLoader

  @FXML // fx:id="sortStudentsButton"
  private Button sortStudentsButton; // Value injected by FXMLLoader

  @FXML // fx:id="sortStudentsButton1"
  private Button sortStudentsButton1; // Value injected by FXMLLoader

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
    
    List<StudentTableRow> rows = students.stream().filter(student -> student.getGradeLevel().equals(gradeLevel)) // Use
                                                                                                                 // getGradeLevel()
                                                                                                                 // here
        .map(student -> {
          return new StudentTableRow(new CheckBox(), student.getName());
        }).toList();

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

    // Get the list of grades available from the model (no need to modify the
    // feature controller)
    List<TOGrade> grades = CoolSuppliesFeatureSet7Controller.getGrades();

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
    List<TOGrade> grades = CoolSuppliesFeatureSet7Controller.getGrades();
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
        return new String[] { name, gradeLevel };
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
    List<TOGrade> grades = CoolSuppliesFeatureSet7Controller.getGrades();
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
    VBox content = new VBox(currentNameLabel, currentNameField, newNameLabel, newNameField, gradeLabel, gradeComboBox);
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

        if (currentName == null || currentName.isEmpty() || newName == null || newName.isEmpty()
            || newGradeLevel == null || newGradeLevel.isEmpty()) {
          ViewUtils.showError("All fields are required.");
          return null;
        }
        return new String[] { currentName, newName, newGradeLevel };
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
  public void ordersClicked(ActionEvent event) {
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
  void selectGradesTab(Event event) {
    refreshGradeButtons();
  }

  private void refreshGradeButtons() {
    gridPane.getChildren().clear();
    List<TOGrade> grades = CoolSuppliesFeatureSet7Controller.getGrades();

    for (int i = 0; i < grades.size(); i++) {
      String gradeName = grades.get(i).getLevel();

      Button gradeButton = new Button(gradeName);
      gradeButton
          .setStyle("-fx-background-color: #FFD700; -fx-text-fill: #000; -fx-font-size: 14px; -fx-font-weight: bold;");
      gradeButton.setMinWidth(120);
      gradeButton.setMinHeight(50);

      // Add context menu for update/delete options
      ContextMenu contextMenu = new ContextMenu();
      MenuItem updateMenuItem = new MenuItem("Update");
      updateMenuItem.setOnAction(event -> updateGrade(gradeName, grades));
      MenuItem deleteMenuItem = new MenuItem("Delete");
      deleteMenuItem.setOnAction(event -> deleteGrade(gradeName, grades));
      contextMenu.getItems().addAll(updateMenuItem, deleteMenuItem);

      gradeButton
          .setOnContextMenuRequested(event -> contextMenu.show(gradeButton, event.getScreenX(), event.getScreenY()));

      gradeButton.setOnMouseClicked((MouseEvent event) -> {
        if (event.getClickCount() == 1) {
          System.out.println("Grade selected: " + gradeName);
        }
      });

      gridPane.add(gradeButton, i % 3, i / 3); // Arrange buttons in a grid
    }
    updateGradeButtons();
  }

  private void updateGrade(String gradeName, List<TOGrade> grades) {
    TextInputDialog dialog = new TextInputDialog(gradeName);
    dialog.setTitle("Update Grade");
    dialog.setHeaderText("Edit the name of the grade:");
    dialog.setContentText("Grade:");

    dialog.showAndWait().ifPresent(newGradeName -> {
      if (!newGradeName.isEmpty() && CoolSuppliesFeatureSet7Controller.getGrade(gradeName) != null) {
        CoolSuppliesFeatureSet7Controller.updateGrade(gradeName, newGradeName);
        refreshGradeButtons();
      } else {
        showAlert("Invalid Grade", "The grade name is either empty or already exists.");
      }
    });
  }

  private void deleteGrade(String gradeName, List<TOGrade> grades) {
    CoolSuppliesFeatureSet7Controller.deleteGrade(gradeName);
    refreshGradeButtons();
  }

  private void showAlert(String title, String content) {
    Alert alert = new Alert(Alert.AlertType.WARNING);
    alert.setTitle(title);
    alert.setHeaderText(null);
    alert.setContentText(content);
    alert.showAndWait();
  }

  @FXML
  void addNewGrade(ActionEvent event) {
    TextInputDialog dialog = new TextInputDialog();
    dialog.setTitle("Add Grade");
    dialog.setHeaderText("Enter the name of the new grade:");
    dialog.setContentText("Grade:");

    List<TOGrade> grades = CoolSuppliesFeatureSet7Controller.getGrades();
    int numberOfGrades = grades.size();

    dialog.showAndWait().ifPresent(gradeName -> {
      if (!gradeName.isEmpty()
          && CoolSuppliesFeatureSet7Controller.getGrade(gradeName) == null & numberOfGrades <= 12) {
        CoolSuppliesFeatureSet7Controller.addGrade(gradeName);
        refreshGradeButtons();
      } else if (numberOfGrades > 12) {
        showAlert("Invalid Grade",
            "The maximum number of grades hs been reached. Please delete a grade before adding a new one.");
      } else {
        showAlert("Invalid Grade", "The grade name is either empty or already exists.");
      }
    });
  }

}