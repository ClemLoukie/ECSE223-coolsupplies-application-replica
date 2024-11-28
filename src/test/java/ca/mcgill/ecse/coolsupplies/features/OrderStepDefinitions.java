package ca.mcgill.ecse.coolsupplies.features;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.controller.*;
import ca.mcgill.ecse.coolsupplies.model.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet6Controller;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureOrderController;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.Assert;

import java.util.List;
import java.util.Map;

public class OrderStepDefinitions {
  private CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
  private List<TOOrder> ordersList = new ArrayList<TOOrder>();
  private static String error = "";

  /**
   * @author Maxime Courchesne
   */
  @Given("the following parent entities exist in the system")
  public void the_following_parent_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
    List<Map<String, String>> parents = dataTable.asMaps(String.class, String.class);
    for (Map<String, String> parent : parents) {
      String name = parent.get("name");
      int phoneNumber = Integer.parseInt(parent.get("phoneNumber"));
      String email = parent.get("email");
      String password = parent.get("password");
      coolSupplies.addParent(email, password, name, phoneNumber);
    }
  }

  /**
   * @author Maxime Courchesne
   */
  @Given("the following grade entities exist in the system")
  public void the_following_grade_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
    List<Map<String, String>> grades = dataTable.asMaps(String.class, String.class);
    for (Map<String, String> grade : grades) {
      String level = grade.get("level");
      coolSupplies.addGrade(level);
    }
  }

  /**
   * @author Maxime Courchesne
   */
  @Given("the following student entities exist in the system")
  public void the_following_student_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
    List<Map<String, String>> students = dataTable.asMaps(String.class, String.class);
    for (Map<String, String> student : students) {
      String name = student.get("name");
      String gradeLevel = student.get("gradeLevel");
      Grade grade = Grade.getWithLevel(gradeLevel);
      coolSupplies.addStudent(name, grade);
    }
  }

  /**
   * @author Maxime Courchesne
   */
  @Given("the following student entities exist for a parent in the system")
  public void the_following_student_entities_exist_for_a_parent_in_the_system(
      io.cucumber.datatable.DataTable dataTable) {
    List<Map<String, String>> students = dataTable.asMaps(String.class, String.class);
    for (Map<String, String> student : students) {
      String name = student.get("name");
      String parentEmail = student.get("parentEmail");
      CoolSuppliesFeatureSet6Controller.addStudentToParent(name, parentEmail);
    }
  }

  /**
   * @author Maxime Courchesne
   */
  @Given("the following item entities exist in the system")
  public void the_following_item_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
    List<Map<String, String>> items = dataTable.asMaps(String.class, String.class);
    for (Map<String, String> item : items) {
      String name = item.get("name");
      int price = Integer.parseInt(item.get("price"));
      coolSupplies.addItem(name, price);
    }
  }

  /**
   * @author Maxime Courchesne
   */
  @Given("the following grade bundle entities exist in the system")
  public void the_following_grade_bundle_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
    List<Map<String, String>> gradeBundles = dataTable.asMaps(String.class, String.class);
    for (Map<String, String> gradeBundle : gradeBundles) {
      String bundleName = gradeBundle.get("name");
      int discount = Integer.parseInt(gradeBundle.get("discount"));
      String gradeLevel = gradeBundle.get("gradeLevel");
      Grade grade = Grade.getWithLevel(gradeLevel);
      coolSupplies.addBundle(bundleName, discount, grade);
    }
    
  }

  /**
   * @author Maxime Courchesne
   */
  @Given("the following bundle item entities exist in the system")
  public void the_following_bundle_item_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
    List<Map<String, String>> bundlesItems = dataTable.asMaps(String.class, String.class);
    for (Map<String, String> bundlesItem : bundlesItems) {
      int quantity = Integer.parseInt(bundlesItem.get("quantity"));
      String gradeBundleName = bundlesItem.get("gradeBundleName");
      String itemName = bundlesItem.get("itemName");
      String level = bundlesItem.get("level");
      CoolSuppliesFeatureSet5Controller.addBundleItem(quantity, level, itemName, gradeBundleName);
    }
  }

  /**
   * @author Clementine Ruiz
   */
  @Given("the following order entities exist in the system")
  public void the_following_order_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
    List<Map<String, String>> orders = dataTable.asMaps(String.class, String.class);

    for (Map<String, String> order : orders) {
      int number = Integer.parseInt(order.get("number"));
      Date date = Date.valueOf(order.get("date"));

      String status = order.get("status"); // returns null if not there
      String authorizationCode = order.get("authorizationCode"); // returns null if not there
      String penaltyAuthorizationCode = order.get("penaltyAuthorizationCode"); // returns null if not there

      CoolSuppliesFeatureSet6Controller.startOrder(number, date, order.get("level"), order.get("parentEmail"),
          order.get("studentName"));
      Order new_order = Order.getWithNumber(number);
      new_order.setAuthorizationCode(authorizationCode); // sets to null if non existent
      new_order.setPenaltyAuthorizationCode(penaltyAuthorizationCode); // sets to null if non existent

      if (status != null) {
        setOrderStatus(new_order, status);
      }
    }
  }

  /**
   * @author Clementine Ruiz
   */
  @Given("the following order item entities exist in the system")
  public void the_following_order_item_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
    List<Map<String, String>> orderItems = dataTable.asMaps(String.class, String.class);

    for (Map<String, String> orderItem : orderItems) {
      int quantity = Integer.parseInt(orderItem.get("quantity"));
      int orderNumber = Integer.parseInt(orderItem.get("orderNumber"));
      Order pointed_order = Order.getWithNumber(orderNumber);
      String itemName = orderItem.get("itemName");
      InventoryItem invItem = null;
      for (GradeBundle gradeBundle : coolSupplies.getBundles()) {
        if (gradeBundle.getName().equals(itemName)) {
          invItem = gradeBundle;
        }
      }

      for (Item item : coolSupplies.getItems()) {
        if (item.getName().equals(itemName)) {
          invItem = item;
        }
      }

      OrderItem newOrderItem = new OrderItem(quantity, coolSupplies, pointed_order, invItem);
      coolSupplies.addOrderItem(newOrderItem);

      Order new_order = Order.getWithNumber(orderNumber);

    }

  }

  /**
   * @author Clementine Ruiz
   */
  @Given("the order {string} is marked as {string}")
  public void the_order_is_marked_as(String string, String string2) {
    Order pointed_order = Order.getWithNumber(Integer.valueOf(string));
    setOrderStatus(pointed_order, string2);
  }

  /**
   * @author Ian Moore
   */
  @When("the parent attempts to update an order with number {string} to purchase level {string} and student with name {string}")
  public void the_parent_attempts_to_update_an_order_with_number_to_purchase_level_and_student_with_name(String string,
      String string2, String string3) {
    int orderNumber = Integer.parseInt(string);
    String purchaseLevel = string2;
    String studentName = string3;

    error = CoolSuppliesFeatureOrderController.updateOrder(orderNumber, purchaseLevel, studentName);
  }

  /**
   * @author Ian Moore
   */
  @When("the parent attempts to add an item {string} with quantity {string} to the order {string}")
  public void the_parent_attempts_to_add_an_item_with_quantity_to_the_order(String string, String string2,
      String string3) {
    String item = string;
    int quantity = Integer.parseInt(string2);
    int orderNumber = Integer.parseInt(string3);

    error = CoolSuppliesFeatureOrderController.addItemToOrder(orderNumber, item, quantity);
  }

  /**
   * @author Ian Moore
   */
  @When("the parent attempts to update an item {string} with quantity {string} in the order {string}")
  public void the_parent_attempts_to_update_an_item_with_quantity_in_the_order(String string, String string2,
      String string3) {
    String item = string;
    int quantity = Integer.parseInt(string2);
    int orderNumber = Integer.parseInt(string3);

    error = CoolSuppliesFeatureOrderController.updateQuantityOfItemInOrder(item, quantity, orderNumber);
  }

  /**
   * @author Ian Moore
   */
  @When("the parent attempts to delete an item {string} from the order {string}")
  public void the_parent_attempts_to_delete_an_item_from_the_order(String string, String string2) {
    String item = string;
    int orderNumber = Integer.parseInt(string2);

    error = CoolSuppliesFeatureOrderController.deleteItemFromOrder(item, orderNumber);
  }

  /**
   * @author Ian Moore
   */
  @When("the parent attempts to get from the system the order with number {string}")
  public void the_parent_attempts_to_get_from_the_system_the_order_with_number(String string) {
    int orderNumber = Integer.parseInt(string);
    TOOrder order = CoolSuppliesFeatureOrderController.viewOrder(orderNumber);

    if (order == null) {
      return;
    }
    ordersList.add(order);
  }

  /**
   * @author Ian Moore
   */
  @When("the parent attempts to cancel the order {string}")
  public void the_parent_attempts_to_cancel_the_order(String string) {
    int orderNumber = Integer.parseInt(string);

    error = CoolSuppliesFeatureOrderController.cancelOrder(orderNumber);
  }

  /**
   * @author Clara Stirling
   */
  @When("the parent attempts to pay for the order {string} with authorization code {string}")
  public void the_parent_attempts_to_pay_for_the_order_with_authorization_code(String orderNumber,
      String authorizationCode) {
    // Call the controller's pay method and check if it succeeds
    error = CoolSuppliesFeatureOrderController.payForOrder(Integer.parseInt(orderNumber), authorizationCode);

  }

  /**
   * @author Clara Stirling
   */
  @When("the admin attempts to start a school year for the order {string}")
  public void the_admin_attempts_to_start_a_school_year_for_the_order(String orderNumber) {
    // Call the start school year method for the specific order
    error = CoolSuppliesFeatureOrderController.startSchoolYear(Integer.parseInt(orderNumber));

  }

  /**
   * @author Clara Stirling
   */
  @When("the parent attempts to pay penalty for the order {string} with penalty authorization code {string} and authorization code {string}")
  public void the_parent_attempts_to_pay_penalty_for_the_order_with_penalty_authorization_code_and_authorization_code(
      String orderNumber, String penaltyAuthCode, String authCode) {
    // Call the controller's pay penalty method
    error = CoolSuppliesFeatureOrderController.payPenaltyForOrder(Integer.parseInt(orderNumber), penaltyAuthCode,
        authCode);
  }

  /**
   * @author Clara Stirling
   */
  @When("the student attempts to pickup the order {string}")
  public void the_student_attempts_to_pickup_the_order(String orderNumber) {
    /// Call the controller's pickup method
    error = CoolSuppliesFeatureOrderController.pickupOrder(Integer.parseInt(orderNumber));
  }

  /**
   * @author Clara Stirling
   */
  @When("the school admin attempts to get from the system all orders")
  public void the_school_admin_attempts_to_get_from_the_system_all_orders() {
    // Retrieve all orders from the system and store orders in the context for the
    // 'Then' verification steps
    ordersList = CoolSuppliesFeatureOrderController.viewOrders();
  }

  /**
   * @author Remy Laurendeau
   */
  @Then("the order {string} shall contain penalty authorization code {string}")
  public void the_order_shall_contain_penalty_authorization_code(String string, String string2) {
    // Write code here that turns the phrase above into concrete action
    Order order = (Order) Order.getWithNumber(Integer.valueOf(string));

    Assert.assertNotNull(order);
    Assert.assertEquals(order.getPenaltyAuthorizationCode(), string2);

  }

  /**
   * @author Remy Laurendeau
   */
  @Then("the order {string} shall not contain penalty authorization code {string}")
  public void the_order_shall_not_contain_penalty_authorization_code(String string, String string2) {
    // Write code here that turns the phrase above into concrete actions
    Order order = (Order) Order.getWithNumber(Integer.valueOf(string));
    Assert.assertNotNull(order);
    Assert.assertNotEquals(order.getPenaltyAuthorizationCode(), string2);
  }

  /**
   * @author Remy Laurendeau
   */
  @Then("the order {string} shall not contain authorization code {string}")
  public void the_order_shall_not_contain_authorization_code(String string, String string2) {
    Order order = (Order) Order.getWithNumber(Integer.valueOf(string));

    Assert.assertNotNull(order);
    Assert.assertNotEquals(order.getAuthorizationCode(), string2);
  }

  /**
   * @author Remy Laurendeau
   */
  @Then("the order {string} shall not exist in the system")
  public void the_order_shall_not_exist_in_the_system(String string) {
    // Write code here that turns the phrase above into concrete actions
    Order order = (Order) Order.getWithNumber(Integer.valueOf(string));
    Assert.assertNull(order);
  }

  /**
   * @author Remy Laurendeau
   */
  @Then("the order {string} shall contain authorization code {string}")
  public void the_order_shall_contain_authorization_code(String string, String string2) {
    // Write code here that turns the phrase above into concrete actions
    Order order = (Order) Order.getWithNumber(Integer.valueOf(string));

    Assert.assertNotNull(order);
    Assert.assertEquals(order.getAuthorizationCode(), string2);
  }

  /**
   * @author Remy Laurendeau
   */
  @Then("the order {string} shall contain {string} item")
  public void the_order_shall_contain_item(String string, String string2) {
    int orderNumber = Integer.parseInt(string);
    int expectedItemCount = Integer.parseInt(string2);

    Order order = Order.getWithNumber(orderNumber);
    assertNotNull(order, "Order with number " + orderNumber + " should exist.");

    int actualItemCount = order.numberOfOrderItems();

    assertEquals(expectedItemCount, actualItemCount,
        "Order " + orderNumber + " should contain " + expectedItemCount + " item.");
  }

  /**
   * @author Remy Laurendeau
   */
  @Then("the order {string} shall not contain {string}")
  public void the_order_shall_not_contain(String string, String string2) {
    Order order = (Order) Order.getWithNumber(Integer.valueOf(string));

    Assert.assertNotNull(order);

    boolean itemFound = false;
    for (OrderItem orderItem : order.getOrderItems()) {
      if (orderItem.getItem().getName().equals(string2)) {
        itemFound = true;
        break;
      }
    }

    Assert.assertFalse(itemFound);
  }

  /**
   * @author Logan Ma
   */
  @Then("the number of order items in the system shall be {string}")
  public void the_number_of_order_items_in_the_system_shall_be(String string) {
    int expectedCount = Integer.parseInt(string);
    int actualCount = coolSupplies.getOrderItems().size();

    assertEquals(expectedCount, actualCount, "Expected " + expectedCount + " order items, but found " + actualCount);
  }

  /**
   * @author Logan Ma
   */
  @Then("the order {string} shall contain {string} items")
  public void the_order_shall_contain_items(String string, String string2) {
    int orderNumber = Integer.parseInt(string);
    int expectedItemCount = Integer.parseInt(string2);

    Order order = Order.getWithNumber(orderNumber);
    assertNotNull(order, "Order with number " + orderNumber + " should exist.");

    int actualItemCount = order.numberOfOrderItems();

    assertEquals(expectedItemCount, actualItemCount,
        "Order " + orderNumber + " should contain " + expectedItemCount + " items.");
  }

  /**
   * @author Logan Ma
   */
  @Then("the order {string} shall not contain {string} with quantity {string}")
  public void the_order_shall_not_contain_with_quantity(String string, String string2, String string3) {
    int orderNumber = Integer.parseInt(string);
    String itemName = string2;
    int expectedQuantity = Integer.parseInt(string3);

    Order order = Order.getWithNumber(orderNumber);
    assertNotNull(order, "Order with number " + orderNumber + " should exist.");

    boolean itemFound = false;
    for (OrderItem orderItem : order.getOrderItems()) {
      if (orderItem.getItem().getName().equals(itemName) && orderItem.getQuantity() == expectedQuantity) {
        itemFound = true;
        break;
      }
    }

    assertFalse(itemFound,
        "Order " + orderNumber + " should not contain " + itemName + " with quantity " + expectedQuantity);
  }

  /**
   * @author Logan Ma
   */
  @Then("the order {string} shall contain {string} with quantity {string}")
  public void the_order_shall_contain_with_quantity(String string, String string2, String string3) {
    int orderNumber = Integer.parseInt(string);
    String itemName = string2;
    int expectedQuantity = Integer.parseInt(string3);

    Order order = Order.getWithNumber(orderNumber);
    assertNotNull(order, "Order with number " + orderNumber + " should exist.");

    boolean itemFound = false;
    for (OrderItem orderItem : order.getOrderItems()) {
      if (orderItem.getItem().getName().equals(itemName) && orderItem.getQuantity() == expectedQuantity) {
        itemFound = true;
        break;
      }
    }

    assertTrue(itemFound,
        "Order " + orderNumber + " should contain " + itemName + " with quantity " + expectedQuantity);
  }

  /**
   * @author Logan Ma
   */
  @Then("the order {string} shall be marked as {string}")
  public void the_order_shall_be_marked_as(String string, String string2) {
    int orderNumber = Integer.parseInt(string);

    Order order = Order.getWithNumber(orderNumber);
    assertNotNull(order, "Order with number " + orderNumber + " should exist.");

    String actualStatus = order.getStatusFullName();

    assertEquals(string2, actualStatus,
        "Order " + orderNumber + " should be marked as " + string2 + ", but was " + actualStatus);
  }

  /**
   * @author Logan Ma
   */
  @Then("the number of orders in the system shall be {string}")
  public void the_number_of_orders_in_the_system_shall_be(String string) {
    int expectedCount = Integer.parseInt(string);
    int actualCount = coolSupplies.getOrders().size();

    assertEquals(expectedCount, actualCount, "Expected " + expectedCount + " orders, but found " + actualCount);
  }

  /**
   * @author Panayiotis Saropoulos
   */
  @Then("the order {string} shall contain level {string} and student {string}")
  public void the_order_shall_contain_level_and_student(String orderNumber, String level, String studentName) {
    // Retrieve the order by its number
    Order order = Order.getWithNumber(Integer.parseInt(orderNumber));

    // Check if the order exists
    assertNotNull(order);

    // Check if the order contains the specified level and student
    // Convert the PurchaseLevel enum to string
    String actualLevel = order.getLevel().name(); // This converts the enum to its string representation

    // Check if the level and student name match the expected values
    assertEquals(level, actualLevel);
    assertEquals(studentName, order.getStudent().getName());
  }

  /**
   * @author Panayiotis Saropoulos
   */
  @Then("the error {string} shall be raised")
  public void the_error_shall_be_raised(String expectedErrorMessage) {
    // Write code here that turns the phrase above into concrete actions
    String actualErrorMessage = error;
    assertTrue(error.contains(expectedErrorMessage), "Expected " + expectedErrorMessage + ", but found " + error);
  }

  /**
   * @author Panayiotis Saropoulos
   */
  @Then("the following order entities shall be presented")
  public void the_following_order_entities_shall_be_presented(io.cucumber.datatable.DataTable dataTable) {
    List<Map<String, String>> orders = dataTable.asMaps(String.class, String.class);
    List<TOOrder> allOrders = ordersList;

    for (Map<String, String> order : orders) {
      int orderNumber = Integer.parseInt(order.get("number"));
      String parentEmail = order.get("parentEmail");
      String date = order.get("date");
      double totalPrice = Double.valueOf(order.get("totalPrice"));
      String level = order.get("level");
      String studentName = order.get("studentName");
      String status = order.get("status");
      String authCode = order.get("authorizationCode");
      String penaltyAuthCode = order.get("penaltyAuthorizationCode");

      boolean found = false;
      for (TOOrder o : allOrders) {
        if (o.getOrderNumber() == orderNumber) {
          found = true;
          assertEquals(parentEmail, o.getParentName());
          assertEquals(date, o.getDate());
          assertEquals(level, o.getLevel());
          assertEquals(studentName, o.getStudentName());
          assertEquals(status, o.getStatus());
          assertEquals(authCode, o.getAuthorizationCode());
          assertEquals(penaltyAuthCode, o.getPenaltyAuthorizationCode());
          assertEquals(totalPrice, o.getTotalPrice());
          break;
        }
      }
      assertTrue(found, "Order with number " + orderNumber + " not found.");
    }
  }

  /**
   * @author Panayiotis Saropoulos
   */
  @Then("the following order items shall be presented for the order with number {string}")
  public void the_following_order_items_shall_be_presented_for_the_order_with_number(String string,
      io.cucumber.datatable.DataTable dataTable) {
    TOOrder currentOrder = null;
    for (TOOrder order : ordersList) {
      if (order.getOrderNumber() == Integer.valueOf(string)) {
        currentOrder = order;
      }
    }

    // Assert that the order exists
    assertNotNull(currentOrder);

    // Get the list of order items from the order
    List<Map<String, String>> orderItems = dataTable.asMaps(String.class, String.class);

    // Assert that the number of order items in the order matches the number of
    // order items in the data table
    assertEquals(orderItems.size(), currentOrder.getOrderItems().size());

    // Iterate through the order items in the data table
    for (Map<String, String> orderItem : orderItems) {
      // Get the item name and quantity from the data table
      String itemName = orderItem.get("itemName");
      int quantity = Integer.parseInt(orderItem.get("quantity"));

      // Assert that the order contains the item with the correct quantity
      boolean itemFound = false;
      for (TOOrderItems oItem : currentOrder.getOrderItems()) {
        if (oItem.getItemName().equals(itemName) && Integer.valueOf(oItem.getQuantity()) == quantity) {
          itemFound = true;
          break;
        }
      }
      assertTrue(itemFound, "Order " + currentOrder.getOrderNumber() + " does not contain item " + itemName
          + " with quantity " + quantity);
    }
  }

  /**
   * @author Panayiotis Saropoulos
   */
  @Then("no order entities shall be presented")
  public void no_order_entities_shall_be_presented() {
    List<TOOrder> allOrders = ordersList;
    assertTrue(allOrders.isEmpty(), "Expected no orders to be presented, but found some.");
  }

  // ____________________________________Helper
  // Functions____________________________________

  private void setOrderStatus(Order o, String status) {

    // We assume the initial status is Started
    if (status.equals("Started")) {
      return;
    }
    if (status.equals("Penalized")) {
      o.startSchoolYear(); // penalizes as nothing has been paid

    } else {
      if (o.getAuthorizationCode() == null) { // if no auth code, hardcode auth code to set status to paid
        o.payForOrder("9999", true);
      } else { // if auth code is provided
        o.payForOrder(o.getAuthorizationCode(), true);
      }
      if (!status.equals("Paid")) {
        o.startSchoolYear(); // sets status to prepared
        if (status.equals("PickedUp")) {
          o.pickupOrder(); // sets status to pickedup
        }
      }
    }

  }

  private static Student findStudentByName(String name) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (Student student : coolSupplies.getStudents()) {
      if (student.getName().equals(name)) {
        return student;
      }
    }
    return null;
  }

  private static Parent findParentByName(String name) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (Parent parent : coolSupplies.getParents()) {
      if (parent.getName().equals(name)) {
        return parent;
      }
    }
    return null;
  }

  private static BundleItem.PurchaseLevel getLevelFromString(String level) {
    if (level.equals("Mandatory")) {
      return BundleItem.PurchaseLevel.Mandatory;
    } else if (level.equals("Recommended")) {
      return BundleItem.PurchaseLevel.Recommended;
    } else {
      return BundleItem.PurchaseLevel.Optional;
    }
  }

  private static Order getOrderByNumber(int number) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (Order order : coolSupplies.getOrders()) {
      if (order.getNumber() == number) {
        return order; // Found existing order
      }
    }
    return null; // No order found with this number
  }

  private static GradeBundle getBundleByName(String name) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (GradeBundle bundle : coolSupplies.getBundles()) {
      if (bundle.getName() == name) {
        return bundle;
      }
    }
    return null; // No bundle found with this name
  }

  private static Item getItemByName(String name) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (Item item : coolSupplies.getItems()) {
      if (item.getName() == name) {
        return item;
      }
    }
    return null; // No bundle found with this name
  }

  private static BundleItem getBundleItem(String name) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (BundleItem bundleItem : coolSupplies.getBundleItems()) {
      if (bundleItem.getItem().getName() == name) {
        return bundleItem;
      }
    }
    return null; // No bundle item found with this name
  }
}
