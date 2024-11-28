package ca.mcgill.ecse.coolsupplies.javafx.fxml.controller;

import ca.mcgill.ecse.coolsupplies.ViewUtils;
import ca.mcgill.ecse.coolsupplies.controller.*;
import ca.mcgill.ecse.coolsupplies.javafx.fxml.controller.OrderPageController.OrderItemsTableRow;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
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
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.Node;
import org.checkerframework.checker.units.qual.C;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


public class MainPageController {

    @FXML
    private Button addItemButton;

    @FXML
    private TableColumn<AllItemsTableRow, String> allItemNameColumn;
    @FXML
    private TableColumn<AllItemsTableRow, Integer> allItemsPriceColumn;
    @FXML
    private TableView<AllItemsTableRow> allItemsTableView;
    @FXML
    private Button deleteItemButton;
    @FXML
    private Button editItemButton;
    @FXML
    private TableColumn<AllItemsTableRow, CheckBox> selectColumnAllItems;







    @FXML
  private TextField searchTextField;
  @FXML
  private TableView<StudentTableRow> studentsTableView;
  @FXML
  private TableColumn<StudentTableRow, String> gradeNameColumn;
  @FXML
  private TableColumn<StudentTableRow, String> studentNameColumn;
    @FXML
    private TableColumn<StudentTableRow, String> studentParentColumn;

    @FXML
    private TableView<ParentTableRow> parentsTableView;
    @FXML
    private TableColumn<ParentTableRow, CheckBox> selectColumnParent;
    @FXML
    private TableColumn<ParentTableRow, String> parentNameColumn;
    @FXML
    private TableColumn<ParentTableRow, Integer> parentPhoneNumberColumn;
    @FXML
    private TableColumn<ParentTableRow, String> parentNameOptionalColumn;
    @FXML
    private Label parentDetailsText;

    // @@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@@ might want to remove the two next lines
    @FXML private TableView<ItemTableRow> itemsTableView;
    @FXML private TableColumn<ItemTableRow, String> bundleNameColumn;
    @FXML private TableColumn<ItemTableRow, String> itemNameColumn;
    @FXML
    private TableColumn<ItemTableRow, Integer> itemQuantityColumn;
    @FXML
    private TableColumn<ItemTableRow, String> itemImportanceColumn;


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

    @FXML
    private Label gradeLabel;

    @FXML
    private Label discountLabel;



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

  @FXML // fx:id="deleteStudentsButton1"
  private Button deleteParentsButton; // Value injected by FXMLLoader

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
    @FXML private Button sortBundlesButton;

    @FXML
    public void editBundles(ActionEvent event) {
      if (selectedBundle == null) {
        ViewUtils.showError("Please select a bundle to update.");
        return;
      }

      Dialog<String[]> dialog = new Dialog<>();
      dialog.setTitle("Update Bundle");
      dialog.setHeaderText("Edit the details of the selected bundle:");

      dialog.getDialogPane().setStyle("-fx-background-color: #FEDC67;");

      // TextField for new name (pre-filled with current name)
      TextField nameField = new TextField(selectedBundle);
      nameField.setPromptText("Enter new bundle name");

      // TextField for new discount
      TextField discountField = new TextField();
      discountField.setPromptText("Enter new discount percentage (0-100)");

      // ComboBox for grade level
      ComboBox<String> gradeLevelComboBox = new ComboBox<>();
      gradeLevelComboBox.setPromptText("Select new grade level");

      // Populate ComboBox with grade levels
      List<TOGrade> grades = CoolSuppliesFeatureSet7Controller.getGrades();
      for (TOGrade grade : grades) {
          gradeLevelComboBox.getItems().add(grade.getLevel());
      }

      // Labels
      Label nameLabel = new Label("New Bundle Name:");
      nameLabel.setStyle("-fx-font-weight: bold;");
      Label discountLabel = new Label("New Discount:");
      discountLabel.setStyle("-fx-font-weight: bold;");
      Label gradeLevelLabel = new Label("New Grade Level:");
      gradeLevelLabel.setStyle("-fx-font-weight: bold;");

      // Layout
      VBox content = new VBox(nameLabel, nameField, discountLabel, discountField, gradeLevelLabel, gradeLevelComboBox);
      content.setSpacing(10);
      dialog.getDialogPane().setContent(content);

      // Buttons
      ButtonType updateButtonType = new ButtonType("Update", ButtonBar.ButtonData.OK_DONE);
      dialog.getDialogPane().getButtonTypes().addAll(updateButtonType);

      dialog.setResultConverter(dialogButton -> {
          if (dialogButton == updateButtonType) {
              String name = nameField.getText();
              String discountText = discountField.getText();
              String gradeLevel = gradeLevelComboBox.getValue();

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
          String newName = result[0];
          int newDiscount = Integer.parseInt(result[1]);
          String newGradeLevel = result[2];

          String response = CoolSuppliesFeatureSet4Controller.updateBundle(selectedBundle, newName, newDiscount, newGradeLevel);

          if (response.isEmpty()) {
              ViewUtils.showSuccess("Bundle updated successfully.");
              refreshBundleButtons(); // Refresh the bundles list dynamically
              // Update `selectedBundle` reference and labels explicitly
              selectedBundle = newName; // Update the `selectedBundle` name to the new name
              gradeLabel.setText(newGradeLevel);
              discountLabel.setText(String.format("%d%%", newDiscount)); // Format as percentage

              // Explicitly refresh the bundle data
              refreshBundleData(newName); // Updates data tied to the new bundle

          } else {
              ViewUtils.showError("Failed to update bundle: " + response);
          }
          updateItemsTable(selectedBundle);
      });



    }
    private void refreshBundleData(String bundleName) {
        if (bundleName == null || bundleName.isEmpty()) {
            gradeLabel.setText("");
            discountLabel.setText("");
            return;
        }

        // Retrieve the updated bundle details using the bundle name
        TOGradeBundle updatedBundle = CoolSuppliesFeatureSet4Controller.getBundles().stream()
                .filter(bundle -> bundle.getName().equals(bundleName))
                .findFirst()
                .orElse(null);

        // Update grade and discount labels if the bundle is found
        if (updatedBundle != null) {
            gradeLabel.setText(updatedBundle.getGradeLevel());

            if (CoolSuppliesFeatureSet4Controller.getNumberItemsInBundle(bundleName) < 2){
                discountLabel.setText(String.format("%d%%", 0));
            } else{
                discountLabel.setText(String.format("%d%%", updatedBundle.getDiscount()));
            }

        }
    }

    @FXML
    public void initialize() {
        initializeStudentsTable();
        initializeParentsTable();
        initializeBundlesTable();
        initializeAllItemsTable();



        updateStudentsTable();
        updateParentsTable();
        updateItemTable();
        updateGradeButtons(); // Populate grade buttons when the page loads
        updateBundleButtons(); // Populate bundle buttons when the page loads
    }



    private void initializeStudentsTable() {
        // Bind properties to the FXML-defined columns
        gradeNameColumn.setCellValueFactory(new PropertyValueFactory<>("gradeName"));
        studentNameColumn.setCellValueFactory(new PropertyValueFactory<>("studentName"));
        studentParentColumn.setCellValueFactory(new PropertyValueFactory<>("studentParent"));
    }

    private void initializeBundlesTable() {
        bundleNameColumn.setCellValueFactory(new PropertyValueFactory<>("bundleName"));
        itemNameColumn.setCellValueFactory(new PropertyValueFactory<>("itemName")); // Bind to "itemName"
        itemQuantityColumn.setCellValueFactory(new PropertyValueFactory<>("quantity")); // Bind to "quantity"
        itemImportanceColumn.setCellValueFactory(new PropertyValueFactory<>("importance")); // Bind to "importance"
    }

  // Method to update the students table based on the selected grade
  private void updateStudentsTable(String gradeLevel) {
    List<TOStudent> students = CoolSuppliesFeatureSet2Controller.getStudents();

    List<StudentTableRow> rows = students.stream().filter(student -> student.getGradeLevel().equals(gradeLevel)) // Use
                                                                                                                 // getGradeLevel()
                                                                                                                 // here
        .map(student -> {
          return new StudentTableRow(student.getGradeLevel(), student.getName(),
                  CoolSuppliesFeatureSet2Controller.getParentName(student.getName()));
        }).toList();

        studentsTableView.setItems(FXCollections.observableArrayList(rows));
    }

    private void updateStudentsTable() {
      List<String> allGrades = CoolSuppliesFeatureSet7Controller.getGrades().stream().map(g -> g.getLevel()).toList();
      List<TOStudent> allStudents = new ArrayList<>();

      for (String gradeName : allGrades) {
        allStudents.addAll(CoolSuppliesFeatureSet2Controller.getStudentsInGrade(gradeName));
      }

      List<StudentTableRow> rows = allStudents.stream()
      .map(student -> {
        return new StudentTableRow(student.getGradeLevel(), student.getName(),
                CoolSuppliesFeatureSet2Controller.getParentName(student.getName()));
      }).toList();

      studentsTableView.setItems(FXCollections.observableArrayList(rows));
    }

  private void updateItemsTable(String bundleName) {
    if (bundleName == null || bundleName.isEmpty()) {
        ViewUtils.showError("Please select a bundle to view items.");
        return;
    }

    List<TOBundleItem> items = CoolSuppliesFeatureSet5Controller.getBundleItems(bundleName);

    List<ItemTableRow> rows = items.stream()
        .map(item -> new ItemTableRow(item.getGradeBundleName(), item.getItemName(), item.getQuantity(), item.getLevel()))
        .toList();

    itemsTableView.setItems(FXCollections.observableArrayList(rows));
      // Retrieve the selected bundle details
      List<TOGradeBundle> bundles = CoolSuppliesFeatureSet4Controller.getBundles();
      TOGradeBundle selectedBundle = bundles.stream()
              .filter(bundle -> bundle.getName().equals(bundleName))
              .findFirst()
              .orElse(null);

      if (selectedBundle != null) {
          // Update the labels for grade and discount
          gradeLabel.setText(selectedBundle.getGradeLevel());
          discountLabel.setText(String.format("%d%%", selectedBundle.getDiscount())); // Format as percentage
      } else {
          // Clear labels if the bundle is not found
          gradeLabel.setText("");
          discountLabel.setText("");
      }
  }

  private void updateItemsTable() {
      // Clear grade and discount labels as this method shows all bundles
      gradeLabel.setText("");
      discountLabel.setText("");
      List<String> allBundles = CoolSuppliesFeatureSet4Controller.getBundles().stream().map(b -> b.getName()).toList();
      List<TOBundleItem> allBundleItems = new ArrayList<>();

      for (String bundleName : allBundles) {
        allBundleItems.addAll(CoolSuppliesFeatureSet5Controller.getBundleItems(bundleName));
      }

    List<ItemTableRow> rows = allBundleItems.stream()
            .map(item -> new ItemTableRow(item.getGradeBundleName(), item.getItemName(), item.getQuantity(), item.getLevel()))
            .toList();

    itemsTableView.setItems(FXCollections.observableArrayList(rows));

  }



    @FXML
    public void deleteStudentsClicked(ActionEvent event) {
        // Check if a grade is selected
        if (selectedGradeLevel == null) {
            ViewUtils.showError("Please select a grade to delete students.");
            return;
        }

        // Try to get the list of selected rows (where checkboxes are ticked)
        ObservableList<StudentTableRow> selectedRows = FXCollections.observableArrayList();

        for (StudentTableRow row : studentsTableView.getItems()) {
            if (row.isSelected()) {
                selectedRows.add(row);
            }
        }

        // If no rows are selected, prompt the user to input a student name
        String studentNameToDelete = null;
        if (selectedRows.isEmpty()) {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Delete Student");
            dialog.setHeaderText("Delete a Student");
            dialog.setContentText("Please enter the student's name:");

            dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");
            studentNameToDelete = dialog.showAndWait().orElse(null);

            if (studentNameToDelete != null && !studentNameToDelete.trim().isEmpty()) {
                // Delete the students by name
                String result = CoolSuppliesFeatureSet2Controller.deleteStudent(studentNameToDelete.trim());

                if (result.isEmpty()) {
                    ViewUtils.showSuccess("Student(s) deleted successfully.");
                    // Refresh the table for the specific grade level
                    updateStudentsTable(selectedGradeLevel);
                } else {
                    ViewUtils.showError(result);
                }
            } else {
                ViewUtils.showError("No student name was provided or selected.");
            }

        } else {
            // Otherwise, gather student names from the selected rows
            StringBuilder names = new StringBuilder();
            for (StudentTableRow selectedRow : selectedRows) {
                names.append(selectedRow.getStudentName()).append(", ");
            }
            studentNameToDelete = names.length() > 0 ? names.substring(0, names.length() - 2) : null;

            String[] emailsArray = studentNameToDelete.split(",");
            for (String email : emailsArray) {
                String trimmedEmail = email.trim();
                if (!trimmedEmail.isEmpty()) {
                    String result = CoolSuppliesFeatureSet2Controller.deleteStudent(trimmedEmail);

                    if (result.isEmpty()) {
                        ViewUtils.showSuccess("Student " + trimmedEmail + " deleted successfully.");
                        updateStudentsTable(selectedGradeLevel);
                    } else {
                        ViewUtils.showError("Error deleting " + trimmedEmail + ": " + result);
                    }
                }
            }
        }
    }



    @FXML
    public void deleteItemsClicked(ActionEvent event) {
      // Check if a bundle is selected
      if (selectedBundle == null) {
          ViewUtils.showError("Please select a bundle to be able to delete items.");
          return;
      }

      // Try to get the list of selected rows (where checkboxes are ticked)
      ObservableList<ItemTableRow> selectedRows = FXCollections.observableArrayList();

      // Loop through the items in the table view and add the selected rows to the
      // ObservableList
      for (ItemTableRow row : itemsTableView.getItems()) {
        if (row.isSelected()) {
          selectedRows.add(row);
        }
      }

      // If no row is selected via checkbox, show a dialog to manually enter an item
      // name
      if (selectedRows.isEmpty()) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Delete Item From Bundle");
        dialog.setHeaderText("Delete an Item from the Selected Bundle");
        dialog.setContentText("Please enter the item's name:");

        // Apply yellow background to the entire dialog pane
        dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

        String itemToDelete = dialog.showAndWait().orElse(null);
        if (itemToDelete != null && !itemToDelete.trim().isEmpty()) {
          // Proceed with deleting the item by name
          String result = CoolSuppliesFeatureSet5Controller.deleteBundleItem(itemToDelete, selectedBundle);
          if (result.isEmpty()) {
            ViewUtils.showSuccess("Item " + itemToDelete + " deleted successfully from the bundle.");
            updateItemsTable(selectedBundle);
          } else {
            ViewUtils.showError(result);
          }
        } else {
          ViewUtils.showError("No item name was provided or selected.");
        }
      } else {
        // If rows are selected via checkbox, proceed to delete selected items
        for (ItemTableRow selectedRow : selectedRows) {
            String itemToDelete = selectedRow.getItemName();
            String result = CoolSuppliesFeatureSet5Controller.deleteBundleItem(itemToDelete, selectedBundle);

            if (result.isEmpty()) {
                ViewUtils.showSuccess("Item " + itemToDelete + " deleted successfully from the bundle.");
            } else {
                ViewUtils.showError("Error deleting " + itemToDelete + ": " + result);
            }
        }

        // Refresh the table after deletion
        updateItemsTable(selectedBundle);


      }
    }


    @FXML
    public void testMethod(ActionEvent event) {

    }

    private List<ToggleButton> gradeButtons = new ArrayList<>();  // List to track the grade buttons
    private ToggleGroup gradeToggleGroup = new ToggleGroup();

    public void updateGradeButtons() {
        gradesVBox.getChildren().clear();  // Clear existing grade buttons
        gradeButtons.clear();  // Clear the list of buttons

        // Get the list of grades available from the model (no need to modify the feature controller)
        List<TOGrade> grades = CoolSuppliesFeatureSet7Controller.getGrades();

        // Dynamically create and add a ToggleButton for each grade
        for (TOGrade grade : grades) {
            ToggleButton gradeButton = new ToggleButton(grade.getLevel());
//            gradeButton.setOnAction(this::handleGradeButtonClick); // Handle button click
            gradeButton.setToggleGroup(gradeToggleGroup);

            // Optionally add an image to the button
            Image image = new Image(getClass().getResource("../pictures/apple.png").toExternalForm());
            ImageView imageView = new ImageView(image); // Adjust image path if necessary
            imageView.setFitHeight(24);
            imageView.setFitWidth(24);
            gradeButton.setGraphic(imageView);

            // Add the grade button to the VBox
            gradesVBox.getChildren().add(gradeButton);

            // Store the grade button in the list
            gradeButtons.add(gradeButton);
        }
    }
    private List<ToggleButton> bundleButtons = new ArrayList<>();  // List to track the bundle buttons
    private ToggleGroup bundleToggleGroup = new ToggleGroup();

    public void updateBundleButtons() {
        bundlesVBox.getChildren().clear();  // Clear existing bundle buttons
        bundleButtons.clear();  // Clear the list of buttons

        // Get the list of bundles from the model
        List<TOGradeBundle> bundles = CoolSuppliesFeatureSet4Controller.getBundles();

        // Dynamically create and add a ToggleButton for each bundle
        for (TOGradeBundle bundle : bundles) {
            ToggleButton bundleButton = new ToggleButton(bundle.getName());
            bundleButton.setToggleGroup(bundleToggleGroup);

            // Optionally add an image to the button (uncomment if needed)
            // Image image = new Image(getClass().getResource("../pictures/bundle.png").toExternalForm());
            // ImageView imageView = new ImageView(image);
            // imageView.setFitHeight(24);
            // imageView.setFitWidth(24);
            // bundleButton.setGraphic(imageView);

            // Add the bundle button to the VBox
            bundlesVBox.getChildren().add(bundleButton);

            // Store the bundle button in the list
            bundleButtons.add(bundleButton);
        }
    }

    private String selectedGradeLevel = null; // Variable to track selected grade
    private String selectedBundle = null; // Variable to track selected bundle

//    private void handleGradeButtonClick(ActionEvent event) {
//        ToggleButton clickedButton = (ToggleButton) event.getSource();
//
//        // Unselect all other buttons
//        for (ToggleButton button : gradeButtons) {
//            button.setSelected(false);  // Unselect each button
//        }
//
//        // Select the clicked button
//        clickedButton.setSelected(true);  // Only the clicked button will remain selected
//
//        // Store the selected grade level and update the student table
//        selectedGradeLevel = clickedButton.getText();
//        updateStudentsTable(selectedGradeLevel);  // Update the student table based on the selected grade
//    }


    public static class StudentTableRow {
        private String gradeName;
        private String studentName;
        private String studentParent;

        private boolean isSelected;

        public StudentTableRow(String gradeName, String studentName, String studentParent) {
            this.gradeName = gradeName;
            this.studentName = studentName;
            this.studentParent = studentParent;
        }

        public String getGradeName() {
            return gradeName;
        }

        public String getStudentName() {
            return studentName;
        }
        public String getStudentParent() {
            return studentParent;
        }

        public boolean isSelected() {
            return isSelected;
        }

        // Update the selection status of the row
        private void setSelected(boolean selected) {
            this.isSelected = selected;
        }
    }



    public static class ItemTableRow {
        private String bundleName;
        private String itemName;
        private int quantity;
        private String importance;
        private boolean isSelected;

        public ItemTableRow(String bundleName, String itemName, int quantity, String importance) {
            this.bundleName = bundleName;
            this.itemName = itemName;
            this.quantity = quantity;
            this.importance = importance;

            // Add listener to checkbox to update selection when the checkbox is checked or
            // unchecked
        }

        public String getBundleName() {
          return bundleName;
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

        public boolean isSelected() {
          return isSelected;
        }

        // Update the selection status of the row
        private void setSelected(boolean selected) {
          this.isSelected = selected;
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
                if (gradeLevel.equals(selectedGradeLevel)) {
                  updateStudentsTable(selectedGradeLevel);
                } else if (selectedGradeLevel == null) {
                  updateStudentsTable();
                }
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
                ViewUtils.showSuccess("Item updated successfully in the bundle.");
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
    public void addParentsClicked(ActionEvent event) {
        try {
            // Load the ListOfOrdersPage.fxml
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/ca/mcgill/ecse/coolsupplies/javafx/fxml/pages/RegisterParentPage.fxml"));
            Parent listOfOrdersPage = loader.load();

            // Get the current stage
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

            // Set the new scene
            stage.setScene(new Scene(listOfOrdersPage));
            stage.show();

        } catch (IOException e) {
            // Handle the exception
            e.printStackTrace();
            ViewUtils.showError("Unable to load the Register Parent page.");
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
  void selectStudentsTab(Event event) {
      updateGradeButtons();
      updateStudentsTable();
      gradeToggleGroup.selectedToggleProperty().addListener(new ChangeListener<Toggle>() {
        @Override
        public void changed(ObservableValue<? extends Toggle> observable, Toggle oldValue, Toggle newValue) {
          if (oldValue == newValue || newValue == null) {
            updateStudentsTable();
          } else {
            selectedGradeLevel = ((ToggleButton) newValue).getText();

            updateStudentsTable(selectedGradeLevel);
          }

          if (newValue == null) {
            selectedGradeLevel = null;
          }
        }
      });
  }

  @FXML
  void selectGradesTab(Event event) {
    refreshGradeButtons();
  }

  private void refreshGradeButtons() {
    gridPane.getChildren().clear();
    List<TOGrade> grades = CoolSuppliesFeatureSet7Controller.getGrades();
        // Predefined colors for buttons
      List<String> colors = List.of(
              "#FFD700", // Gold
              "#FF69B4", // HotPink
              "#40E0D0", // Turquoise
              "#6CBD78", // Green
              "#FF4500", // OrangeRed
              "#9370DB", // MediumPurple
              "#FFA500", // Orange
              "#1E90FF", // DodgerBlue
              "#FF9092"  // Beach
      );
    for (int i = 0; i < grades.size(); i++) {
      String gradeName = grades.get(i).getLevel();
        // Assign a color from the list, cycling if there are more grades than colors
        String color = colors.get(i % colors.size());

      Button gradeButton = new Button(gradeName);
        gradeButton.setStyle(
                String.format("-fx-background-color: %s; -fx-text-fill: #000; -fx-font-size: 14px; -fx-font-weight: bold;", color)
        );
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
  }

    @FXML
void selectBundlesTab(Event event) {
    refreshBundleButtons();
    updateItemsTable();
    bundleToggleGroup.selectedToggleProperty().addListener(new ChangeListener<Toggle>() {
      @Override
      public void changed(ObservableValue<? extends Toggle> observable, Toggle oldValue, Toggle newValue) {
        if (oldValue == newValue || newValue == null) {
          updateItemsTable();
        } else {
          // Update the selected bundle
          selectedBundle = ((ToggleButton) newValue).getText();  // Assuming the button text is the bundle name
          // Perform any additional actions for the selected bundle
          updateItemsTable(selectedBundle);  // Update the items table based on the selected bundle
            refreshBundleData(selectedBundle);
        }

        if (newValue == null) {
          selectedBundle = null;
        }
      }
    });
}

private void refreshBundleButtons() {
    bundlesVBox.getChildren().clear(); // Clear existing buttons

    List<TOGradeBundle> bundles = CoolSuppliesFeatureSet4Controller.getBundles();

    for (TOGradeBundle bundle : bundles) {
        ToggleButton bundleButton = new ToggleButton(bundle.getName());
        bundleButton.setToggleGroup(bundleToggleGroup);
        bundlesVBox.getChildren().add(bundleButton); // Add to UI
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
        updateStudentsTable(gradeName);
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
        updateItemsTable();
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

    @FXML
    void addNewBundle(ActionEvent event) {
        Dialog<String[]> dialog = new Dialog<>();
        dialog.setTitle("Add Bundle");
        dialog.setHeaderText("Enter the details of the new bundle:");

        dialog.getDialogPane().setStyle("-fx-background-color: #FEDC67;");

        TextField nameField = new TextField();
        nameField.setPromptText("Enter bundle name");

        TextField discountField = new TextField();
        discountField.setPromptText("Enter discount percentage (0-100)");

        ComboBox<String> gradeLevelComboBox = new ComboBox<>();
        gradeLevelComboBox.setPromptText("Select grade level");

        List<TOGrade> grades = CoolSuppliesFeatureSet7Controller.getGrades();
        for (TOGrade grade : grades) {
            gradeLevelComboBox.getItems().add(grade.getLevel());
        }

        Label nameLabel = new Label("Bundle Name:");
        nameLabel.setStyle("-fx-font-weight: bold;");
        Label discountLabel = new Label("Discount:");
        discountLabel.setStyle("-fx-font-weight: bold;");
        Label gradeLevelLabel = new Label("Grade Level:");
        gradeLevelLabel.setStyle("-fx-font-weight: bold;");

        VBox content = new VBox(nameLabel, nameField, discountLabel, discountField, gradeLevelLabel, gradeLevelComboBox);
        content.setSpacing(10);
        dialog.getDialogPane().setContent(content);

        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                String name = nameField.getText();
                String discountText = discountField.getText();
                String gradeLevel = gradeLevelComboBox.getValue();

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

            String response = CoolSuppliesFeatureSet4Controller.addBundle(name, discount, gradeLevel);

            if (response.isEmpty()) {
                ViewUtils.showSuccess("Bundle added successfully.");
                refreshBundleButtons(); // Refresh the bundles list dynamically
                updateItemsTable();
            } else {
                ViewUtils.showError("Failed to add bundle: " + response);
            }
        });
    }




    @FXML
    public void removeBundle(ActionEvent event) {
        if (selectedBundle == null) {
            ViewUtils.showError("Please select a bundle to remove.");
            return;
        }

        String response = CoolSuppliesFeatureSet4Controller.deleteBundle(selectedBundle);

        if (response.isEmpty()) {
            ViewUtils.showSuccess("Bundle removed successfully.");
            updateItemsTable();
            refreshBundleButtons(); // Ensure UI reflects the removal
        } else {
            ViewUtils.showError(response);
        }
        updateItemsTable();

    }

    //------------ AllItems tab methods --------

    public static class AllItemsTableRow {
        private CheckBox selectCheckBox;
        private String itemName;
        private int itemPrice;
        private boolean isSelected;

        public AllItemsTableRow(CheckBox selectCheckBox, String itemName, int itemPrice) {
            this.selectCheckBox = selectCheckBox;
            this.itemName = itemName;
            this.itemPrice = itemPrice;

            // Add listener to checkbox to update selection when the checkbox is checked or unchecked
            selectCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
                setSelected(newValue); // Update the row's selection state
            });

            // Initialize selection state
            setSelected(selectCheckBox.isSelected());
        }

        public String getItemName() {
            return itemName;
        }

        public int getItemPrice() {
            return itemPrice;
        }


        public CheckBox getSelectCheckBox() {
            return selectCheckBox;
        }

        public boolean isSelected() {
            return isSelected;
        }

        // Update the selection status of the row
        private void setSelected(boolean selected) {
            this.isSelected = selected;
        }
    }

    private void initializeAllItemsTable() {
        // Bind properties to the FXML-defined columns
        selectColumnAllItems.setCellValueFactory(new PropertyValueFactory<>("selectCheckBox"));
        allItemNameColumn.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        allItemsPriceColumn.setCellValueFactory(new PropertyValueFactory<>("itemPrice"));

        selectColumnAllItems.setCellFactory(column -> new TableCell<AllItemsTableRow, CheckBox>() {
            @Override
            protected void updateItem(CheckBox item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    AllItemsTableRow currItem = getTableView().getItems().get(getIndex());
                    setGraphic(currItem.getSelectCheckBox());
                }
            }
        });
    }

    @FXML
    public void addItemClicked(ActionEvent event) {
        // Create a custom dialog
        Dialog<String[]> dialog = new Dialog<>();
        dialog.setTitle("Add Item");
        dialog.setHeaderText("Add a New Item");

        // Apply yellow background to the entire dialog pane
        dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

        // Create fields for input
        TextField nameField = new TextField();
        nameField.setPromptText("Enter item name");

        TextField priceField = new TextField();
        priceField.setPromptText("Enter item price");

        // Create labels with bold text
        Label nameLabel = new Label("Name:");
        nameLabel.setStyle("-fx-font-weight: bold;"); // Make "Name" label bold
        Label priceLabel = new Label("Item Price:");
        priceLabel.setStyle("-fx-font-weight: bold;"); // Make "Item price" label bold

        // Layout
        VBox content = new VBox(nameLabel, nameField, priceLabel, priceField);
        content.setSpacing(10);
        dialog.getDialogPane().setContent(content);

        // Add buttons
        ButtonType addButtonType = new ButtonType("Add", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType);

        // Process input
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == addButtonType) {
                String name = nameField.getText();
                String price = priceField.getText();
                if (name == null || name.isEmpty() || price == null || price.isEmpty()) {
                    ViewUtils.showError("Item name and price are required.");
                    return null;
                }

                try {
                    Integer.parseInt(price); // Validate that price is numeric
                } catch (NumberFormatException e) {
                    ViewUtils.showError("Price number must be a valid number.");
                    return null;
                }
                if (Integer.parseInt(price) < 0) {
                    ViewUtils.showError("An item price must be positive.");
                    return null;
                }

                return new String[] { name, price };
            }
            return null;
        });

        dialog.showAndWait().ifPresent(result -> {
            String name = result[0];
            int price = Integer.parseInt(result[1]);
            String response = CoolSuppliesFeatureSet3Controller.addItem(name, price);

            if (response.isEmpty()) {
                ViewUtils.showSuccess("Item added successfully.");
                updateItemTable();
            } else {
                ViewUtils.showError(response);
            }
        });
    }

    public void updateItemTable() {
        List<TOItem> items = CoolSuppliesFeatureSet3Controller.getItems();

        List<AllItemsTableRow> rows = items.stream()
                .map(item -> new AllItemsTableRow(new CheckBox(), item.getName(), item.getPrice()))
                .toList();

        allItemsTableView.setItems(FXCollections.observableArrayList(rows));
    }


    @FXML
    public void deleteItemClicked(ActionEvent event) {
        // Try to get the list of selected rows (where checkboxes are ticked)
        List<AllItemsTableRow> selectedRows = allItemsTableView.getItems().stream()
                .filter(AllItemsTableRow::isSelected) // Only selected rows
                .toList();

        // If no row is selected via checkbox, show a dialog to manually enter a parent name
        if (selectedRows.isEmpty()) {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Delete item");
            dialog.setHeaderText("Delete an item");
            dialog.setContentText("Please enter the item's name:");

            // Apply yellow background to the entire dialog pane
            dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

            String itemNameToDelete = dialog.showAndWait().orElse(null);
            if (itemNameToDelete != null && !itemNameToDelete.trim().isEmpty()) {
                // Proceed with deleting the parent by name
                String result = CoolSuppliesFeatureSet3Controller.deleteItem(itemNameToDelete.trim());
                if (result.isEmpty()) {
                    ViewUtils.showSuccess("Item deleted successfully.");
                    // Refresh the parent table
                    updateItemTable();
                } else {
                    ViewUtils.showError(result);
                }
            } else {
                ViewUtils.showError("No item name was provided.");
            }
        } else {
            // If rows are selected via checkbox, proceed to delete selected parents
            for (AllItemsTableRow selectedRow : selectedRows) {
                String itemNameToDelete = selectedRow.getItemName();
                String result = CoolSuppliesFeatureSet3Controller.deleteItem(itemNameToDelete);

                if (result.isEmpty()) {
                    ViewUtils.showSuccess(itemNameToDelete + " deleted successfully.");
                } else {
                    ViewUtils.showError("Error deleting " + itemNameToDelete + ": " + result);
                }
            }

            // Refresh the table after deletion
            updateItemTable();
        }
    }

    @FXML
    public void editItemClicked(ActionEvent event) {
        // Create a custom dialog
        Dialog<String[]> dialog = new Dialog<>();
        dialog.setTitle("Edit Item");
        dialog.setHeaderText("Edit an Existing Item");

        // Apply yellow background to the entire dialog pane
        dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

        // Create fields for input
        TextField nameField = new TextField();
        nameField.setPromptText("Enter item's name");
        TextField newPriceField = new TextField();
        newPriceField.setPromptText("Enter new price");
        TextField newNameField = new TextField();
        newNameField.setPromptText("Enter new name");

        // Create labels
        Label nameLabel = new Label("Name:");
        nameLabel.setStyle("-fx-font-weight: bold;");
        Label newPriceLabel = new Label("New Price:");
        newPriceLabel.setStyle("-fx-font-weight: bold;");
        Label newNameLabel = new Label("New Name:");
        newNameLabel.setStyle("-fx-font-weight: bold;");

        // Layout
        VBox content = new VBox(nameLabel, nameField, newPriceLabel, newPriceField,
                newNameLabel, newNameField);
        content.setSpacing(10);
        dialog.getDialogPane().setContent(content);

        // Add buttons
        ButtonType editButtonType = new ButtonType("Edit", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(editButtonType);

        // Process input
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == editButtonType) {
                String name = nameField.getText();
                String newPrice = newPriceField.getText();
                String newName = newNameField.getText();

                // Validate input
                if (newPrice.isEmpty() || newName.isEmpty()) {
                    ViewUtils.showError("All fields are required.");
                    return null;
                }

                try {
                    Integer.parseInt(newPrice); // Validate that phone number is numeric
                } catch (NumberFormatException e) {
                    ViewUtils.showError("Price number must be a valid number.");
                    return null;
                }
                if (Integer.parseInt(newPrice) < 0) {
                    ViewUtils.showError("An item price must be positive.");
                    return null;
                }

                return new String[] { name, newPrice, newName };
            }
            return null;
        });

        dialog.showAndWait().ifPresent(result -> {
            String name = result[0];
            int newPrice = Integer.parseInt(result[1]);
            String newName = result[2];

            // Call the controller method to update the parent
            String response = CoolSuppliesFeatureSet3Controller.updateItem(name, newName, newPrice);

            if (response.isEmpty()) {
                ViewUtils.showSuccess("Item details updated successfully.");
                updateItemTable();
            } else {
                ViewUtils.showError(response);
            }
        });
    }

    //------------ Parent tab methods --------

    public static class ParentTableRow {
        private CheckBox selectCheckBox;
        private String parentName;
        private String parentNameOptional;
        private int parentPhoneNumber;
        private boolean isSelected;

        public ParentTableRow(CheckBox selectCheckBox, String parentName, String parentNameOptional, int parentPhoneNumber) {
            this.selectCheckBox = selectCheckBox;
            this.parentName = parentName;
            this.parentNameOptional = parentNameOptional;
            this.parentPhoneNumber = parentPhoneNumber;

            // Add listener to checkbox to update selection when the checkbox is checked or unchecked
            selectCheckBox.selectedProperty().addListener((observable, oldValue, newValue) -> {
                setSelected(newValue); // Update the row's selection state
            });

            // Initialize selection state
            setSelected(selectCheckBox.isSelected());
        }

        public String getParentName() {
            return parentName;
        }

        public String getParentNameOptional() {
            return parentNameOptional;
        }

        public int getParentPhoneNumber() {
            return parentPhoneNumber;
        }

        public CheckBox getSelectCheckBox() {
            return selectCheckBox;
        }

        public boolean isSelected() {
            return isSelected;
        }

        // Update the selection status of the row
        private void setSelected(boolean selected) {
            this.isSelected = selected;
        }
    }

    private void initializeParentsTable() {
        // Bind properties to the FXML-defined columns
        selectColumnParent.setCellValueFactory(new PropertyValueFactory<>("selectCheckBox"));
        parentNameColumn.setCellValueFactory(new PropertyValueFactory<>("parentName"));
        parentNameOptionalColumn.setCellValueFactory(new PropertyValueFactory<>("parentNameOptional"));
        parentPhoneNumberColumn.setCellValueFactory(new PropertyValueFactory<>("parentPhoneNumber"));

        selectColumnParent.setCellFactory(column -> new TableCell<ParentTableRow, CheckBox>() {
            @Override
            protected void updateItem(CheckBox item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    ParentTableRow parent = getTableView().getItems().get(getIndex());
                    setGraphic(parent.getSelectCheckBox());
                }
            }
        });


        parentsTableView.setRowFactory(tv -> {
            TableRow<ParentTableRow> row = new TableRow<>();
            row.setOnMouseEntered(event -> {
                ParentTableRow parent = row.getItem();
                if (parent != null) {
                    List<TOStudent> studentsOfParent = CoolSuppliesFeatureSet6Controller.getStudentsOfParent(parent.getParentName());
                    String studentNames = studentsOfParent.stream()
                            .map(TOStudent::getName)
                            .collect(Collectors.joining(", ")); // Join student names into a single string


                    // Determine the details text
                    String detailsText;
                    if (studentNames.isEmpty()) {
                        detailsText = String.format("No students associated with %s", parent.getParentName());
                    } else {
                        detailsText = String.format("Students associated with %s are: %s", parent.getParentName(), studentNames);
                    }

                    // Set the details text
                    parentDetailsText.setText(detailsText);
                }
            });
            row.setOnMouseExited(event -> parentDetailsText.setText("")); // Clear text when the mouse exits
            return row;
        });
    }


    public void updateParentsTable() {
        List<TOParent> parents = CoolSuppliesFeatureSet1Controller.getParents();

        List<ParentTableRow> rows = parents.stream()
                .map(parent -> new ParentTableRow(new CheckBox(), parent.getEmail(), parent.getName(), parent.getPhoneNumber()))
                .toList();

        parentsTableView.setItems(FXCollections.observableArrayList(rows));
    }


    @FXML
    public void deleteParentsClicked(ActionEvent event) {
        // Try to get the list of selected rows (where checkboxes are ticked)
        List<ParentTableRow> selectedRows = parentsTableView.getItems().stream()
                .filter(ParentTableRow::isSelected) // Only selected rows
                .toList();

        // If no rows are selected, prompt the user to input a parent's name (email)
        String parentEmailToDelete = null;
        if (selectedRows.isEmpty()) {
            TextInputDialog dialog = new TextInputDialog();
            dialog.setTitle("Delete Parent");
            dialog.setHeaderText("Delete a Parent");
            dialog.setContentText("Please enter the parent's email:");

            dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");
            parentEmailToDelete = dialog.showAndWait().orElse(null);
        } else {
            // Otherwise, gather the parent emails from the selected rows
            StringBuilder emails = new StringBuilder();
            for (ParentTableRow selectedRow : selectedRows) {
                emails.append(selectedRow.getParentName()).append(", ");
            }
            parentEmailToDelete = emails.length() > 0 ? emails.substring(0, emails.length() - 2) : null;
        }

        // Proceed only if a valid parent email is provided
        if (parentEmailToDelete != null && !parentEmailToDelete.trim().isEmpty()) {

            // Delete the parent by email
            if (!parentEmailToDelete.contains(",")) {
                String result = CoolSuppliesFeatureSet1Controller.deleteParent(parentEmailToDelete.trim());
                if (result.isEmpty()) {
                    ViewUtils.showSuccess("Parent deleted successfully.");
                    // Refresh the parent table
                    updateParentsTable();
                } else {
                    ViewUtils.showError(result);
                }
            } else{
                String[] emailsArray = parentEmailToDelete.split(",");
                for (String email : emailsArray) {
                    String trimmedEmail = email.trim();
                    if (!trimmedEmail.isEmpty()) {
                        String result = CoolSuppliesFeatureSet1Controller.deleteParent(trimmedEmail);

                        if (result.isEmpty()) {
                            ViewUtils.showSuccess("Parent " + trimmedEmail + " deleted successfully.");
                            updateParentsTable();
                        } else {
                            ViewUtils.showError("Error deleting " + trimmedEmail + ": " + result);
                        }
                    }
                }
            }

        } else {
            ViewUtils.showError("No parent email was provided or selected.");
        }
    }


    @FXML
    public void editParentsClicked(ActionEvent event) {
        // Create a custom dialog
        Dialog<String[]> dialog = new Dialog<>();
        dialog.setTitle("Edit Parent");
        dialog.setHeaderText("Edit an Existing Parent");

        // Apply yellow background to the entire dialog pane
        dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

        // Create fields for input
        TextField emailField = new TextField();
        emailField.setPromptText("Enter parent's email");
        TextField newPasswordField = new TextField();
        newPasswordField.setPromptText("Enter new password");
        TextField newNameField = new TextField();
        newNameField.setPromptText("Enter new name");
        TextField newPhoneNumberField = new TextField();
        newPhoneNumberField.setPromptText("Enter new phone number");

        // Create labels
        Label emailLabel = new Label("Email:");
        emailLabel.setStyle("-fx-font-weight: bold;");
        Label newPasswordLabel = new Label("New Password:");
        newPasswordLabel.setStyle("-fx-font-weight: bold;");
        Label newNameLabel = new Label("New Name:");
        newNameLabel.setStyle("-fx-font-weight: bold;");
        Label newPhoneNumberLabel = new Label("New Phone Number:");
        newPhoneNumberLabel.setStyle("-fx-font-weight: bold;");

        // Layout
        VBox content = new VBox(emailLabel, emailField, newPasswordLabel, newPasswordField,
                newNameLabel, newNameField, newPhoneNumberLabel, newPhoneNumberField);
        content.setSpacing(10);
        dialog.getDialogPane().setContent(content);

        // Add buttons
        ButtonType editButtonType = new ButtonType("Edit", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(editButtonType);

        // Process input
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == editButtonType) {
                String email = emailField.getText();
                String newPassword = newPasswordField.getText();
                String newName = newNameField.getText();
                String newPhoneNumber = newPhoneNumberField.getText();

                // Validate input
                if (newPassword.isEmpty() || newName.isEmpty() || newPhoneNumber.isEmpty()) {
                    ViewUtils.showError("All fields are required.");
                    return null;
                }

                try {
                    Integer.parseInt(newPhoneNumber); // Validate that phone number is numeric
                } catch (NumberFormatException e) {
                    ViewUtils.showError("Phone number must be a valid number.");
                    return null;
                }

                return new String[] { email, newPassword, newName, newPhoneNumber };
            }
            return null;
        });

        dialog.showAndWait().ifPresent(result -> {
            String email = result[0];
            String newPassword = result[1];
            String newName = result[2];
            int newPhoneNumber = Integer.parseInt(result[3]);

            // Call the controller method to update the parent
            String response = CoolSuppliesFeatureSet1Controller.updateParent(email, newPassword, newName, newPhoneNumber);

            if (response.isEmpty()) {
                ViewUtils.showSuccess("Parent details updated successfully.");
                updateParentsTable();
            } else {
                ViewUtils.showError(response);
            }
        });
    }

    @FXML
    public void editStudentsOfParentClicked(ActionEvent event) {
      Dialog<String[]> dialog = new Dialog<>();
      dialog.setTitle("Edit Students of Parent");
      dialog.setHeaderText("Edit Students of an Existing Parent");

      // Apply yellow background to the entire dialog pane
      dialog.getDialogPane().setStyle("-fx-background-color: FEDC67;");

      // Set up labels
      Label parentLabel = new Label("Parent:");
      parentLabel.setStyle("-fx-font-weight: bold;");
      Label operationLabel = new Label("Choose an operation to perform:");
      operationLabel.setStyle("-fx-font-weight: bold;");
      Label studentLabel = new Label("Choose a student:");
      studentLabel.setStyle("-fx-font-weight: bold;");

      // Initialize choice boxes
      ChoiceBox<String> parentBox;
      ChoiceBox<String> operationBox = new ChoiceBox<>(FXCollections.observableArrayList("Add", "Remove"));
      ChoiceBox<String> studentBox = new ChoiceBox<>();

      Text studentsDescription = new Text("Students of parent:");
      studentsDescription.setStyle("-fx-font-weight: bold;");
      Text studentsText = new Text();
      ScrollPane scrollPane = new ScrollPane(studentsText);
      VBox studentListBox = new VBox(studentsDescription, scrollPane);
      studentListBox.setVisible(false);

      // Get parent options
      ObservableList<String> parentOptions = FXCollections.observableArrayList();
      for (TOParent p: CoolSuppliesFeatureSet1Controller.getParents()) {
        parentOptions.add(p.getEmail());
      }
      parentBox = new ChoiceBox<>(parentOptions);

      // VBox
      VBox content = new VBox(parentLabel, parentBox, operationLabel, operationBox, studentLabel, studentBox,
              studentsDescription, scrollPane);
      content.setSpacing(10);
      dialog.getDialogPane().setContent(content);

      // Add buttons
      ButtonType editButtonType = new ButtonType("Done", ButtonBar.ButtonData.OK_DONE);
      dialog.getDialogPane().getButtonTypes().add(editButtonType);

      parentBox.setOnAction(action -> {
        if (parentBox.getValue() != null) {
          if (operationBox.getValue() != null) {
            updateStudentBox(parentBox, operationBox, studentBox);
          }
          List<TOStudent> studentsOfParent =
                  CoolSuppliesFeatureSet6Controller.getStudentsOfParent(parentBox.getValue());
          studentsText.setText(String.join(", ", studentsOfParent.stream().map(s -> s.getName()).toList()));
          studentListBox.setVisible(true);
        }
      });

      operationBox.setOnAction(action -> {

        if (parentBox.getValue() != null) { if (operationBox.getValue() != null) {
          updateStudentBox(parentBox, operationBox, studentBox);
        }
        List<TOStudent> studentsOfParent =
                CoolSuppliesFeatureSet6Controller.getStudentsOfParent(parentBox.getValue());
        studentsText.setText(String.join(", ", studentsOfParent.stream().map(s -> s.getName()).toList()));
        studentListBox.setVisible(true);
      }
      });

      dialog.setResultConverter(dialogButton -> {
        if (dialogButton == editButtonType) {
            String parent = parentBox.getValue();
            String operation = operationBox.getValue();
            String studentName = studentBox.getValue();

            if (CoolSuppliesFeatureSet2Controller.getParentName(studentName) != null && operation.equals("Add")){
                ViewUtils.showError("Student already has a parent");
                return null;

            }
            return new String[]{parent,operation ,studentName};
        }
        return null;
      });

      dialog.showAndWait().ifPresent(result -> {
        if (result != null) {
            String email = result[0];
            String operation = result[1];
            String student = result[2];

            String response = "";
            if (operation != null && student != null) {
                if (operation.equals("Add")) {
                    response = CoolSuppliesFeatureSet6Controller.addStudentToParent(student, email);
                } else if (operation.equals("Remove")) {
                    response = CoolSuppliesFeatureSet6Controller.deleteStudentFromParent(student, email);
                }
            }

            if (!response.isEmpty()) {
                ViewUtils.showError(response);
            } else {
                // After the student is added or removed, we need to update the grade level table

                // Get the grade level of the student
                TOStudent studentInfo = CoolSuppliesFeatureSet2Controller.getStudent(student);
                String studentGradeLevel = studentInfo != null ? studentInfo.getGradeLevel() : null;

                // Now update the table for the student's grade
                updateStudentsTable(studentGradeLevel);
            }
        }
      });


    }

    private void updateStudentBox(ChoiceBox<String> parentB, ChoiceBox<String> operationB, ChoiceBox<String> studentB) {
      try {
        // Update student add and remove options
        List<String> studentAddOptions = new ArrayList<>();
        List<String> studentRemoveOptions = new ArrayList<>();

        List<TOStudent> allStudents = CoolSuppliesFeatureSet2Controller.getStudents();
        List<TOStudent> studentsOfParent = CoolSuppliesFeatureSet6Controller.getStudentsOfParent(parentB.getValue());
        List<String> allNames = allStudents.stream().map(s -> s.getName()).toList();
        List<String> parentStudentNames = studentsOfParent.stream().map(s -> s.getName()).toList();

        for (String name: allNames) {
          if (parentStudentNames.contains(name)) {
            studentRemoveOptions.add(name);
          } else {
            studentAddOptions.add(name);
          }
        }

        if (operationB.getValue().equals("Add")) {
          studentB.setItems(FXCollections.observableArrayList(studentAddOptions));
        } else if (operationB.getValue().equals("Remove")) {
          studentB.setItems(FXCollections.observableArrayList(studentRemoveOptions));
        } else if (!parentB.getValue().isEmpty()){
          ViewUtils.showError("Invalid operation selected");
        }
      } catch (Exception e) {
        ViewUtils.showError("Invalid parent selected");
      }
    }
}