package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet2Controller;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet4Controller;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet5Controller;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet7Controller;
import ca.mcgill.ecse.coolsupplies.controller.TOBundleItem;
import ca.mcgill.ecse.coolsupplies.controller.TOGrade;
import ca.mcgill.ecse.coolsupplies.controller.TOGradeBundle;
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


import java.util.List;


public class MainPageController {

    @FXML private TextField searchTextField;
    @FXML private TableView<StudentTableRow> studentsTableView;
    @FXML private TableColumn<StudentTableRow, CheckBox> selectColumn;
    @FXML private TableColumn<StudentTableRow, String> studentNameColumn;

    // @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ might want to remove the two next lines
    @FXML private TableView<ItemTableRow> itemsTableView;
    @FXML private TableColumn<ItemTableRow, CheckBox> itemSelectColumn;
    @FXML private TableColumn<ItemTableRow, String> itemNameColumn;
    @FXML
    private TableColumn<ItemTableRow, Integer> itemQuantityColumn;
    @FXML
    private TableColumn<ItemTableRow, String> itemImportanceColumn;



    @FXML private ToggleButton grade1StudentsButton;
    @FXML private ToggleButton grade2StudentsButton;
    @FXML private ToggleButton grade3StudentsButton;
    @FXML private ToggleButton grade4StudentsButton;
    @FXML private ToggleButton grade5StudentsButton;
    @FXML private ToggleButton grade6StudentsButton;
    @FXML private ToggleButton grade7StudentsButton;
    @FXML private ToggleButton grade8StudentsButton;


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

    @FXML 
    private VBox bundlesVBox;

    @FXML // fx:id="ordersButton"
    private Button ordersButton; // Value injected by FXMLLoader

    @FXML // fx:id="sortStudentsButton"
    private Button sortStudentsButton; // Value injected by FXMLLoader

    @FXML // fx:id="sortStudentsButton1"
    private Button sortStudentsButton1; // Value injected by FXMLLoader

    // @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@
    @FXML private Button addBundlesButton;
    @FXML private Button editBundlesButton; 
    @FXML private Button deleteBundlesButton;
    @FXML private Button sortBundlesButton;

    @FXML
    public void initialize() {
        initializeStudentsTable();
        initializeBundlesTable();
    
        // Add listeners for enabling/disabling delete buttons
        studentsTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            deleteStudentsButton.setDisable(newSelection == null);
        });
    
        itemsTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            deleteBundlesButton.setDisable(newSelection == null);
        });
    
        updateGradeButtons(); // Populate grade buttons when the page loads
        updateBundleButtons(); // Populate bundle buttons when the page loads
    }
    


    private void initializeStudentsTable() {
        // Bind properties to the FXML-defined columns
        selectColumn.setCellValueFactory(new PropertyValueFactory<>("selectCheckBox"));
        studentNameColumn.setCellValueFactory(new PropertyValueFactory<>("studentName"));
    }

    private void initializeBundlesTable() {
        itemNameColumn.setCellValueFactory(new PropertyValueFactory<>("itemName")); // Bind to "itemName"
        itemQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity")); // Bind to "quantity"
        itemImportanceColumn.setCellValueFactory(new PropertyValueFactory<>("importance")); // Bind to "importance"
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

    private void updateItemsTable(String bundleName) {
        if (bundleName == null || bundleName.isEmpty()) {
            ViewUtils.showError("Please select a bundle to view items.");
            return;
        }
    
        // Retrieve the list of items for the selected bundle
        List<TOBundleItem> items = CoolSuppliesFeatureSet5Controller.getBundleItems(bundleName);
    
        // Convert the list of TOBundleItem objects to ItemTableRow objects
        List<ItemTableRow> rows = items.stream()
                .map(item -> new ItemTableRow(new CheckBox(), item.getItemName(), item.getQuantity(), item.getLevel()))
                .toList();
    
        // Update the table with the new rows
        itemsTableView.setItems(FXCollections.observableArrayList(rows));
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
    @FXML
    public void deleteItemsClicked(ActionEvent event) {
        // Check if a bundle is selected
        if (selectedBundle == null) {
            ViewUtils.showError("Please select a bundle to be able to delete items.");
            return;
        }
    
        // Try to get the name from the selected table row
        ItemTableRow selectedRow = itemsTableView.getSelectionModel().getSelectedItem();
        String itemNameToDelete = null;
    
        if (selectedRow != null) {
            // If a table row is selected, use the item's name
            itemNameToDelete = selectedRow.getItemName();
        } else {
            // If no row is selected, prompt the user for the name
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Delete Item");
            dialog.setHeaderText("Delete an Item");
            dialog.setContentText("Please enter the item's name:");
    
            // Apply yellow background to the entire dialog pane
            dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");
    
            // Get the input from the dialog
            itemNameToDelete = dialog.showAndWait().orElse(null);
    
            // Validate the input
            if (itemNameToDelete != null) {
                itemNameToDelete = itemNameToDelete.trim();
            }
        }
    
        // Proceed only if a valid name is provided
        if (itemNameToDelete != null && !itemNameToDelete.isEmpty()) {
            // Attempt to delete the item
            String result = CoolSuppliesFeatureSet5Controller.deleteBundleItem(itemNameToDelete, selectedBundle);
    
            if (result.isEmpty()) {
                ViewUtils.showSuccess("Item deleted successfully.");
                // Refresh the table for the specific bundle
                updateItemsTable(selectedBundle);
            } else {
                ViewUtils.showError(result);
            }
        } else {
            ViewUtils.showError("No item name was provided or selected.");
        }
    }
    
    @FXML
    public void testMethod(ActionEvent event) {
        
    }



    public void updateGradeButtons() {
        gradesVBox.getChildren().clear(); // Clear existing grade buttons

        // Get the list of grades available from the model (no need to modify the feature controller)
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

    public void updateBundleButtons() {
        bundlesVBox.getChildren().clear(); // Clear existing bundle buttons
    
        // Get the list of bundles from the model
        List<TOGradeBundle> bundles = CoolSuppliesFeatureSet4Controller.getBundles();
    
        // Dynamically create and add a ToggleButton for each bundle
        for (TOGradeBundle bundle : bundles) {
            ToggleButton bundleButton = new ToggleButton(bundle.getName());
            bundleButton.setOnAction(this::handleBundleButtonClick); // Handle button click
    
            // Optionally add an image to the button
            //Image image = new Image(getClass().getResource("../pictures/bundle.png").toExternalForm());
            //ImageView imageView = new ImageView(image);
            //imageView.setFitHeight(24);
            //imageView.setFitWidth(24);
            //bundleButton.setGraphic(imageView);
    
            // Add the bundle button to the VBox
            bundlesVBox.getChildren().add(bundleButton);
        }
    }
    
    private String selectedGradeLevel = null; // Variable to track selected grade
    private String selectedBundle = null; // Variable to track selected bundle

    private void handleBundleButtonClick(ActionEvent event) {
        ToggleButton button = (ToggleButton) event.getSource();
        selectedBundle = button.getText(); // Store the selected bundle
        updateItemsTable(selectedBundle); // Update the items table based on the selected bundle
    }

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



    public static class ItemTableRow {
        private final CheckBox selectCheckBox;
        private final String itemName;
        private final int quantity;
        private final String importance;
    
        public ItemTableRow(CheckBox selectCheckBox, String itemName, int quantity, String importance) {
            this.selectCheckBox = selectCheckBox;
            this.itemName = itemName;
            this.quantity = quantity;
            this.importance = importance;
        }
    
        public CheckBox getSelectCheckBox() {
            return selectCheckBox;
        }
    
        public String getItemName() {
            return itemName;
        }
    
        public int getQuantity() {
            return quantity;
        }
    
        public String getImportance() {
            return importance;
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
    public void addItemsClicked(ActionEvent event) {
        // Ensure a bundle is selected
        if (selectedBundle == null) {
            ViewUtils.showError("Please select a bundle to add items.");
            return;
        }

        // Create a custom dialog
        Dialog<String[]> dialog = new Dialog<>();
        dialog.setTitle("Add Item to Bundle");
        dialog.setHeaderText("Add a New Item to the Selected Bundle");

        // Apply yellow background to the entire dialog pane
        dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

        // Create fields for input
        TextField nameField = new TextField();
        nameField.setPromptText("Enter item name");

        TextField quantityField = new TextField();
        quantityField.setPromptText("Enter item quantity");

        ComboBox<String> levelComboBox = new ComboBox<>();
        levelComboBox.setPromptText("Select purchase level");
        levelComboBox.getItems().addAll("Mandatory", "Recommended", "Optional");

        // Create labels with bold text
        Label nameLabel = new Label("Name:");
        nameLabel.setStyle("-fx-font-weight: bold;");
        Label quantityLabel = new Label("Quantity:");
        quantityLabel.setStyle("-fx-font-weight: bold;");
        Label levelLabel = new Label("Purchase Level:");
        levelLabel.setStyle("-fx-font-weight: bold;");

        // Layout
        VBox content = new VBox(
                nameLabel, nameField,
                quantityLabel, quantityField,
                levelLabel, levelComboBox
        );
        content.setSpacing(10);
        dialog.getDialogPane().setContent(content);

        // Add buttons
        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType);

        // Process input
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                String name = nameField.getText();
                String quantityText = quantityField.getText();
                String level = levelComboBox.getValue();

                // Validate input
                if (name == null || name.isEmpty() || quantityText == null || quantityText.isEmpty() || level == null || level.isEmpty()) {
                    ViewUtils.showError("All fields are required.");
                    return null;
                }

                try {
                    Integer.parseInt(quantityText); // Validate quantity
                } catch (NumberFormatException e) {
                    ViewUtils.showError("Quantity must be a valid integer.");
                    return null;
                }

                return new String[]{quantityText, level, name};
            }
            return null;
        });

        dialog.showAndWait().ifPresent(result -> {
            Integer quantity = Integer.parseInt(result[0]);
            String level = result[1];
            String name = result[2];

            String response = CoolSuppliesFeatureSet5Controller.addBundleItem(quantity, level, name, selectedBundle);

            if (response.isEmpty()) {
                ViewUtils.showSuccess("Item added successfully to the bundle.");
                updateItemsTable(selectedBundle); // Refresh the table for the selected bundle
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
    public void editItemsClicked(ActionEvent event) {
        // Ensure a bundle is selected
        if (selectedBundle == null) {
            ViewUtils.showError("Please select a bundle to edit items.");
            return;
        }
    
        // Create a custom dialog
        Dialog<String[]> dialog = new Dialog<>();
        dialog.setTitle("Edit Item in Bundle");
        dialog.setHeaderText("Edit an Existing Item in the Selected Bundle");
    
        // Apply yellow background to the entire dialog pane
        dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");
    
        // Create fields for input
        TextField currentNameField = new TextField();
        currentNameField.setPromptText("Enter current item name");
        TextField newQuantityField = new TextField();
        newQuantityField.setPromptText("Enter new quantity");
    
        ComboBox<String> newLevelComboBox = new ComboBox<>();
        newLevelComboBox.setPromptText("Select new purchase level");
        newLevelComboBox.getItems().addAll("Mandatory", "Recommended", "Optional");
    
        // Create labels
        Label currentNameLabel = new Label("Current Name:");
        currentNameLabel.setStyle("-fx-font-weight: bold;");
        Label quantityLabel = new Label("New Quantity:");
        quantityLabel.setStyle("-fx-font-weight: bold;");
        Label levelLabel = new Label("New Purchase Level:");
        levelLabel.setStyle("-fx-font-weight: bold;");
    
        // Layout
        VBox content = new VBox(
                currentNameLabel, currentNameField,
                quantityLabel, newQuantityField,
                levelLabel, newLevelComboBox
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
                String newQuantityText = newQuantityField.getText();
                String newLevel = newLevelComboBox.getValue();
    
                // Validate input
                if (currentName == null || currentName.isEmpty() ||
                        newQuantityText == null || newQuantityText.isEmpty() ||
                        newLevel == null || newLevel.isEmpty()) {
                    ViewUtils.showError("All fields are required.");
                    return null;
                }
    
                try {
                    Integer.parseInt(newQuantityText); // Validate quantity
                } catch (NumberFormatException e) {
                    ViewUtils.showError("Quantity must be a valid integer.");
                    return null;
                }
    
                return new String[]{currentName, newQuantityText, newLevel};
            }
            return null;
        });
    
        dialog.showAndWait().ifPresent(result -> {
            String currentName = result[0];
            int newQuantity = Integer.parseInt(result[1]);
            String newLevel = result[2];
    
            // Call the controller's updateBundleItem method
            String response = CoolSuppliesFeatureSet5Controller.updateBundleItem(currentName, selectedBundle, newQuantity, newLevel);
    
            if (response.isEmpty()) {
                ViewUtils.showSuccess("Item updated successfully.");
                updateItemsTable(selectedBundle); // Refresh the items table for the selected bundle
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
    public void sortItemsClicked(ActionEvent event) {
        // Get the current items in the table
        ObservableList<ItemTableRow> rows = itemsTableView.getItems();
    
        // Sort the rows alphabetically by item name
        rows.sort((row1, row2) -> row1.getItemName().compareToIgnoreCase(row2.getItemName()));
    
        // Set the sorted list back to the table
        itemsTableView.setItems(FXCollections.observableArrayList(rows));
    }
    
    @FXML
    public void adminClicked(ActionEvent event) {

    }
    @FXML
    public void ordersClicked(ActionEvent event) {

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
            gradeButton.setStyle("-fx-background-color: #FFD700; -fx-text-fill: #000; -fx-font-size: 14px; -fx-font-weight: bold;");
            gradeButton.setMinWidth(120);
            gradeButton.setMinHeight(50);

            // Add context menu for update/delete options
            ContextMenu contextMenu = new ContextMenu();
            MenuItem updateMenuItem = new MenuItem("Update");
            updateMenuItem.setOnAction(event -> updateGrade(gradeName, grades));
            MenuItem deleteMenuItem = new MenuItem("Delete");
            deleteMenuItem.setOnAction(event -> deleteGrade(gradeName, grades));
            contextMenu.getItems().addAll(updateMenuItem, deleteMenuItem);

            gradeButton.setOnContextMenuRequested(event -> contextMenu.show(gradeButton, event.getScreenX(), event.getScreenY()));

            gradeButton.setOnMouseClicked((MouseEvent event) -> {
                if (event.getClickCount() == 1) {
                    System.out.println("Grade selected: " + gradeName);
                }
            });

            gridPane.add(gradeButton, i % 3, i / 3); // Arrange buttons in a grid
        }
    }

    @FXML
void selectBundlesTab(Event event) {
    refreshBundleButtons();
}

private void refreshBundleButtons() {
    gridPane.getChildren().clear(); // Clear existing buttons

    // Retrieve the list of bundles
    List<TOGradeBundle> bundles = CoolSuppliesFeatureSet4Controller.getBundles();

    for (int i = 0; i < bundles.size(); i++) {
        String bundleName = bundles.get(i).getName();

        // Create a button for each bundle
        Button bundleButton = new Button(bundleName);
        bundleButton.setStyle("-fx-background-color: #FFD700; -fx-text-fill: #000; -fx-font-size: 14px; -fx-font-weight: bold;");
        bundleButton.setMinWidth(120);
        bundleButton.setMinHeight(50);

        // Add context menu for update/delete options
        ContextMenu contextMenu = new ContextMenu();
        MenuItem updateMenuItem = new MenuItem("Update");
        updateMenuItem.setOnAction(event -> updateBundle(bundleName, bundles));
        MenuItem deleteMenuItem = new MenuItem("Delete");
        deleteMenuItem.setOnAction(event -> deleteBundle(bundleName, bundles));
        contextMenu.getItems().addAll(updateMenuItem, deleteMenuItem);

        // Show context menu on right-click
        bundleButton.setOnContextMenuRequested(event -> contextMenu.show(bundleButton, event.getScreenX(), event.getScreenY()));

        // Handle bundle button click (e.g., select the bundle)
        bundleButton.setOnMouseClicked((MouseEvent event) -> {
            if (event.getClickCount() == 1) {
                selectedBundle = bundleName; // Update the selected bundle
                System.out.println("Bundle selected: " + bundleName);
                updateItemsTable(bundleName); // Update the items table for the selected bundle
            }
        });

        // Arrange buttons in a grid
        gridPane.add(bundleButton, i % 3, i / 3);
    }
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

    private void updateBundle(String bundleName, List<TOGradeBundle> bundles) {
        // Create a custom dialog for updating the bundle
        Dialog<String[]> dialog = new Dialog<>();
        dialog.setTitle("Update Bundle");
        dialog.setHeaderText("Edit the details of the bundle:");
        
        // Apply yellow background to the dialog pane
        dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");
        
        // Create fields for input
        TextField newNameField = new TextField();
        newNameField.setPromptText("Enter new bundle name");
        
        TextField newDiscountField = new TextField();
        newDiscountField.setPromptText("Enter new discount percentage");
        
        ComboBox<String> gradeLevelComboBox = new ComboBox<>();
        gradeLevelComboBox.setPromptText("Select grade level");
        List<TOGrade> grades = CoolSuppliesFeatureSet7Controller.getGrades();
        grades.forEach(grade -> gradeLevelComboBox.getItems().add(grade.getLevel()));
        
        // Create labels
        Label newNameLabel = new Label("New Bundle Name:");
        newNameLabel.setStyle("-fx-font-weight: bold;");
        
        Label newDiscountLabel = new Label("New Discount:");
        newDiscountLabel.setStyle("-fx-font-weight: bold;");
        
        Label gradeLevelLabel = new Label("New Grade Level:");
        gradeLevelLabel.setStyle("-fx-font-weight: bold;");
        
        // Layout for the dialog content
        VBox content = new VBox(
                newNameLabel, newNameField,
                newDiscountLabel, newDiscountField,
                gradeLevelLabel, gradeLevelComboBox
        );
        content.setSpacing(10);
        dialog.getDialogPane().setContent(content);
        
        // Add buttons
        ButtonType updateButtonType = new ButtonType("Update", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(updateButtonType);
        
        // Process input
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == updateButtonType) {
                String newName = newNameField.getText();
                String newDiscountText = newDiscountField.getText();
                String newGradeLevel = gradeLevelComboBox.getValue();
                
                // Validate input
                if (newName == null || newName.isEmpty() ||
                    newDiscountText == null || newDiscountText.isEmpty() ||
                    newGradeLevel == null || newGradeLevel.isEmpty()) {
                    ViewUtils.showError("All fields are required.");
                    return null;
                }
                
                try {
                    Integer.parseInt(newDiscountText); // Validate discount as integer
                } catch (NumberFormatException e) {
                    ViewUtils.showError("Discount must be a valid integer.");
                    return null;
                }
                
                return new String[]{newName, newDiscountText, newGradeLevel};
            }
            return null;
        });
        dialog.showAndWait().ifPresent(result -> {
            String newName = result[0];
            int newDiscount = Integer.parseInt(result[1]);
            String newGradeLevel = result[2];
            
            String response = CoolSuppliesFeatureSet4Controller.updateBundle(bundleName, newName, newDiscount, newGradeLevel);
            
            if (response.isEmpty()) {
                ViewUtils.showSuccess("Bundle updated successfully.");
                refreshBundleButtons(); // Refresh the bundle UI
            } else {
                ViewUtils.showError(response);
            }
        });
    }


    private void deleteGrade(String gradeName, List<TOGrade> grades) {
        CoolSuppliesFeatureSet7Controller.deleteGrade(gradeName);
        refreshGradeButtons();
    }

    private void deleteBundle(String bundleName, List<TOGradeBundle> bundles) {
        CoolSuppliesFeatureSet4Controller.deleteBundle(bundleName);
        refreshBundleButtons();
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
            if (!gradeName.isEmpty() && CoolSuppliesFeatureSet7Controller.getGrade(gradeName) == null & numberOfGrades <= 12) {
                CoolSuppliesFeatureSet7Controller.addGrade(gradeName);
                refreshGradeButtons();
            } else if (numberOfGrades > 12) {
                showAlert("Invalid Grade", "The maximum number of grades hs been reached. Please delete a grade before adding a new one.");
            }
            else {
                showAlert("Invalid Grade", "The grade name is either empty or already exists.");
            }
        });
    }



    @FXML
    void addNewBundle(ActionEvent event) {
        // Create a custom dialog for adding a bundle
        Dialog<String[]> dialog = new Dialog<>();
        dialog.setTitle("Add Bundle");
        dialog.setHeaderText("Enter the details of the new bundle:");
    
        // Apply yellow background to the dialog pane for better visibility
        dialog.getDialogPane().setStyle("-fx-background-color: #FEDC67;");
    
        // Create input fields for bundle details
        TextField nameField = new TextField();
        nameField.setPromptText("Enter bundle name");
    
        TextField discountField = new TextField();
        discountField.setPromptText("Enter discount percentage (0-100)");
    
        ComboBox<String> gradeLevelComboBox = new ComboBox<>();
        gradeLevelComboBox.setPromptText("Select grade level");
    
        // Populate grade levels from the backend
        List<TOGrade> grades = CoolSuppliesFeatureSet7Controller.getGrades();
        for (TOGrade grade : grades) {
            gradeLevelComboBox.getItems().add(grade.getLevel());
        }
    
        // Create labels with bold styling for each field
        Label nameLabel = new Label("Bundle Name:");
        nameLabel.setStyle("-fx-font-weight: bold;");
        Label discountLabel = new Label("Discount:");
        discountLabel.setStyle("-fx-font-weight: bold;");
        Label gradeLevelLabel = new Label("Grade Level:");
        gradeLevelLabel.setStyle("-fx-font-weight: bold;");
    
        // Layout the input fields and labels
        VBox content = new VBox(
                nameLabel, nameField,
                discountLabel, discountField,
                gradeLevelLabel, gradeLevelComboBox
        );
        content.setSpacing(10);
        dialog.getDialogPane().setContent(content);
    
        // Add "Add" button to the dialog
        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType);
    
        // Process user input when "Add" button is clicked
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                String name = nameField.getText();
                String discountText = discountField.getText();
                String gradeLevel = gradeLevelComboBox.getValue();
    
                // Validate inputs
                if (name == null || name.trim().isEmpty()) {
                    ViewUtils.showError("Bundle name cannot be empty.");
                    return null;
                }
    
                if (discountText == null || discountText.trim().isEmpty()) {
                    ViewUtils.showError("Discount percentage cannot be empty.");
                    return null;
                }
    
                try {
                    int discount = Integer.parseInt(discountText);
                    if (discount < 0 || discount > 100) {
                        ViewUtils.showError("Discount must be between 0 and 100.");
                        return null;
                    }
                } catch (NumberFormatException e) {
                    ViewUtils.showError("Discount must be a valid integer.");
                    return null;
                }
    
                if (gradeLevel == null || gradeLevel.trim().isEmpty()) {
                    ViewUtils.showError("Grade level must be selected.");
                    return null;
                }
    
                return new String[]{name, discountText, gradeLevel};
            }
            return null;
        });
    
        dialog.showAndWait().ifPresent(result -> {
            String name = result[0];
            int discount = Integer.parseInt(result[1]);
            String gradeLevel = result[2];
    
            // Add the bundle via the controller
            String response = CoolSuppliesFeatureSet4Controller.addBundle(name, discount, gradeLevel);
    
            if (response.isEmpty()) {
                ViewUtils.showSuccess("Bundle added successfully.");
                refreshBundleButtons(); // Refresh UI to show the new bundle
            } else {
                ViewUtils.showError("Failed to add bundle: " + response);
            }
        });
    }
    
    

@FXML
public void removeBundle(ActionEvent event) {
    // Ensure a bundle is selected
    if (selectedBundle == null) {
        ViewUtils.showError("Please select a bundle to remove.");
        return;
    }

    // Attempt to remove the bundle
    String response = CoolSuppliesFeatureSet4Controller.deleteBundle(selectedBundle);

    if (response.isEmpty()) {
        // Display success message
        ViewUtils.showSuccess("Bundle removed successfully.");
        
        // Refresh the UI dynamically
        refreshBundleButtons();
    } else {
        // Display error message
        ViewUtils.showError(response);
    }
}


private void addBundleButtonToUI(String bundleName) {
    // Create a button for the new bundle
    ToggleButton bundleButton = new ToggleButton(bundleName);
    bundleButton.setOnAction(this::handleBundleButtonClick); // Handle button click

    // Add the button to the VBox
    bundlesVBox.getChildren().add(bundleButton);
}
}