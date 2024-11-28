package ca.mcgill.ecse.coolsupplies.controller;


import java.util.ArrayList;
import java.util.List;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.BundleItem;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.GradeBundle;
import ca.mcgill.ecse.coolsupplies.model.Item;
import ca.mcgill.ecse.coolsupplies.model.BundleItem.PurchaseLevel;
import ca.mcgill.ecse.coolsupplies.model.Order;
import ca.mcgill.ecse.coolsupplies.model.OrderItem;
import ca.mcgill.ecse.coolsupplies.model.Student;
import ca.mcgill.ecse.coolsupplies.model.InventoryItem;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;

public class CoolSuppliesFeatureOrderController {

  /**
   * This method updates an order with a new purchase level and student. It
   * verifies that the order exists, is in the "Started" state, that the purchase
   * level is valid, and that the student is associated with the same parent as
   * the order. If any of these conditions are not met, it returns an error
   * message on the form of a string.
   * 
   * @param orderNumber         The unique identifier for the order to be updated.
   * @param purchaseLevelString The desired purchase level ("Mandatory",
   *                            "Recommended" or "Optional")
   * @param studentName         The name of the student to be assigned to the
   *                            order, which must exist in the system and be a
   *                            child of the order's parent.
   * @return A message indicating the success or failure of the update and the
   *         reason why it fails if that's the case. Returns an empty string if
   *         the order is successfully updated.
   * @author Maxime Courchesne
   */
  public static String updateOrder(int orderNumber, String purchaseLevelString, String studentName) {
    Order order = Order.getWithNumber(orderNumber);

    if (order == null) {
      return "Order " + orderNumber + " does not exist";
    }

    PurchaseLevel purchaseLevel;
    try {
      purchaseLevel = PurchaseLevel.valueOf(purchaseLevelString);
    } catch (IllegalArgumentException e) {
      return "Purchase level " + purchaseLevelString + " does not exist.";
    }

    Student student = Student.getWithName(studentName);
    if (student == null) {
      return "Student " + studentName + " does not exist.";
    }

    try {
      order.updateOrder(purchaseLevel, student);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (Exception e) {
      return e.getMessage();
    }

    return "";
  }

  /**
   * This method allows a user to add an item to an existing order, provided the
   * order is in the "Started" state. The method checks if the item exists in
   * inventory and validates the specified quantity before adding the item to the
   * order.
   *
   * @param orderNumber The unique identifier of the order to which the item will
   *                    be added. The order must exist in the system.
   * @param itemName    The name of the inventory item to be added to the order.
   *                    The item must exist in the inventory.
   * @param quantity    The quantity of the item to be added. This value must be
   *                    greater than 0.
   * @return An empty string if the item was successfully added to the order.
   *         Otherwise, returns a message indicating why the item could not be
   *         added, such as if the order is not in the "Started" state, the item
   *         already exists in the order, or the quantity is invalid.
   *
   * @author Clara Stirling
   */
  public static String addItemToOrder(int orderNumber, String itemName, int quantity) {
    // Find the order
    Order order = Order.getWithNumber(orderNumber);
    if (order == null) {
      return String.format("Order %d does not exist", orderNumber);
    }

    // Find the item
    InventoryItem item = InventoryItem.getWithName(itemName);
    if (item == null) {
      return String.format("Item %s does not exist.", itemName);
    }

    // Check if the item already exists in the order
    for (OrderItem orderItem : order.getOrderItems()) {
      if (orderItem.getItem().equals(item)) {
        return String.format("Item %s already exists in the order %d.", itemName, orderNumber);
      }
    }

    // Attempt to add item to order
    try {
      order.addItemToOrder(item, quantity);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (Exception e) {
      return e.getMessage();
    }

    return "";
  }

  /**
   * This method updates the quantity of an existing item (can be a bundle) in an
   * order in the CoolSupplies system.
   *
   * @param itemName    The name of the item to update the quantity of. It must
   *                    refer to an existing item in an existing order.
   * @param newQuantity The new quantity of the item. It must be greater than 0.
   * @param orderNumber The number of the order containing the item to be updated.
   *                    The order must already exist in the system and have the
   *                    status of "Started".
   * @return A message indicating the success or failure of the update. Returns an
   *         empty string if the item quantity was updated successfully.
   *         Otherwise, returns a string indicating which parameter constraint was
   *         not respected.
   * @author Ian Moore
   */
  public static String updateQuantityOfItemInOrder(String itemName, int newQuantity, int orderNumber) {
    InventoryItem inventoryItem = InventoryItem.getWithName(itemName);
    // Check that the item exists in CoolSupplies
    if (inventoryItem == null) {
      return "Item " + itemName + " does not exist.";
    }

    Order order = Order.getWithNumber(orderNumber);
    // Check that the order exists in CoolSupplies
    if (order == null) {
      return "Order " + orderNumber + " does not exist";
    }

    // Find the item
    InventoryItem item = InventoryItem.getWithName(itemName);
    if (item == null) {
      return String.format("Item %s does not exist.", itemName);
    }

    // Search for the OrderItem corresponding with the given itemName
    OrderItem orderItem = null;
    for (OrderItem curOrderItem : order.getOrderItems()) {
      if (curOrderItem.getItem() == inventoryItem) {
        orderItem = curOrderItem;
      }
    }

    // The given item wasn't found in the given order
    if (orderItem == null) {
      return "Item " + itemName + " does not exist in the order " + orderNumber + ".";
    }

    // Attempt to update quantity of item in order
    try {
      order.updateQuantityOfItemInOrder(orderItem, newQuantity);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (Exception e) {
      return e.getMessage();
    }

    return "";
  }

  /**
   * This method deletes an item from an existing order in the CoolSupplies
   * system.
   *
   * @param itemName    The name of the item to be deleted. It must refer to an
   *                    existing item in the specified order.
   * @param orderNumber The number of the order from which the item will be
   *                    deleted. The order must exist in the system and be in the
   *                    "Started" state.
   * @return A message indicating the success or failure of the deletion. Returns
   *         an empty string if the item was deleted successfully. Otherwise,
   *         returns a string indicating which parameter constraint was not
   *         respected.
   * @author Panayiotis Saropoulos
   */
  public static String deleteItemFromOrder(String itemName, int orderNumber) {
    // Retrieve the order by its number
    Order order = Order.getWithNumber(orderNumber);
    if (order == null) {
      return "Order " + orderNumber + " does not exist";
    }

    // Retrieve the item by its name
    InventoryItem item = InventoryItem.getWithName(itemName);
    if (item == null) {
      return "Item " + itemName + " does not exist.";
    }

    // Find the OrderItem corresponding to the item
    OrderItem orderItem = null;
    for (OrderItem oi : order.getOrderItems()) {
      if (oi.getItem().equals(item)) {
        orderItem = oi;
        break;
      }
    }

    // Check if the item exists in the order
    if (orderItem == null) {
      return "Item " + itemName + " does not exist in the order " + orderNumber + ".";
    }

    // Attempt to delete item from order
    try {
      order.deleteItemFromOrder(orderItem);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (Exception e) {
      return e.getMessage();
    }

    return "";
  }

  /**
   * This method allows the user to pay for an order with a penalty. If the
   * payment is successful, it will then change the sate of the order to prepared.
   *
   * @param orderNumber The number of the order that will be payed. The order must
   *                    exist
   * @param code        The penalty authorisation code for the payment. The code
   *                    must be the same as the one of the penalty or the order
   *                    will not be payed.
   * @param authCode    The authorisation number of the order. The code must be
   *                    the same as the one of the order or it will not be payed.
   * @return A message indicating the success or failure of the payment. Returns
   *         an empty string if the penalty order was successfully payed.
   *         Otherwise, returns a string indicating which parameter constraint was
   *         not respected.
   *
   * @author Remy Laurendeau
   */
  public static String payPenaltyForOrder(int orderNumber, String code, String authCode) {
    Order order = Order.getWithNumber(orderNumber);

    // Checking if order does not exist
    if (order == null) {
      return "Order " + orderNumber + " does not exist";
    }

    // Attempt to pay order with penalty
    try {
      order.payOrderWithPenalty(code, authCode);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (Exception e) {
      return e.getMessage();
    }

    return "";
  }

  /**
   * Processes payment for an order with the specified order number and
   * authorization code.
   * 
   * @param orderNumber       The unique number identifying the order to be paid.
   * @param authorizationCode The authorization Code required to complete the
   *                          purchase.
   * 
   * @return A message indicating the result of the payment attempt. An empty
   *         message if attempt is successful.
   * 
   * @author Clementine Ruiz
   */
  public static String payForOrder(int orderNumber, String authorizationCode) {
    Order order = Order.getWithNumber(orderNumber); // Get our order

    // Non existent order number
    if (order == null) {
      return "Order " + orderNumber + " does not exist";
    }

    // Attempt to pay order
    try {
      order.payForOrder(authorizationCode, false);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (Exception e) {
      return e.getMessage();
    }

    return "";
  }

  /**
   * This method allows the user to cancel an order if it is in a cancellable
   * state (either "Started" or "Paid"). If the cancellation is successful, the
   * order is deleted from the system.
   *
   * @param orderNumber The unique identifier of the order that will be canceled.
   *                    The order must exist in the system.
   * @return An empty string if the order was successfully canceled. Otherwise,
   *         returns a message indicating why the order could not be canceled,
   *         such as if the order does not exist or is in a non-cancellable state.
   *
   *
   *         This method will only cancel orders that are either in the "Started"
   *         or "Paid" status. If the status is different, an error message will
   *         be returned.
   *
   * @author Clara Stirling
   */
  public static String cancelOrder(int orderNumber) {
    // Find the order
    Order order = Order.getWithNumber(orderNumber);
    if (order == null) {
      return String.format("Order %d does not exist", orderNumber);
    }

    // Check if the order is in a cancellable state
    String status = order.getStatus().name();
    if (!(status.equals("Started") || status.equals("Paid"))) {
      return String.format("Cannot cancel a %s order", camelCaseToLowerWithSpaces(status));
    }

    // Now you can delete the order itself
    try {
      order.delete(); // Assuming Order has a delete method
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (RuntimeException e) {
      return e.getMessage();
    }

    return "";
  }

  /**
   * Retrieves a detailed view of an order, including information about the
   * parent, student, status, order number, date, purchase level, authorization
   * codes, total price, and individual items with their associated bundles,
   * prices, and discounts.
   * 
   * @author Clementine Ruiz
   * 
   * @param orderNumber The unique number identifying the order to be paid.
   * @return a TOOrder object with the necessary information
   */
  public static TOOrder viewOrder(int orderNumber) { // must handle levels
    // Retrieve the specific order by number
    Order order = Order.getWithNumber(orderNumber);
    if (order == null) {
      return null;
    }

    // Gather order details
    String parentEmail = order.getParent().getEmail();
    String studentName = order.getStudent().getName();
    String statusString = order.getStatus().toString();
    String date = order.getDate().toString();
    String levelString = order.getLevel().toString();
    String authorizationCode = order.getAuthorizationCode();
    String penaltyAuthorizationCode = order.getPenaltyAuthorizationCode();

    double totalPrice = 0; // accumulator for the total price
    List<TOOrderItems> itemListFinal = new ArrayList<>();

    // Process each item in the order
    for (OrderItem orderItem : order.getOrderItems()) {
      int quantityInitial = orderItem.getQuantity();
      InventoryItem itemInv = orderItem.getItem();
      String itemName = itemInv.getName();

      if (itemInv instanceof GradeBundle) {
        // Handle bundles by filtering items based on the order's PurchaseLevel
        List<BundleItem> selectedItems = new ArrayList<>();
        for (BundleItem bundleItem : ((GradeBundle) itemInv).getBundleItems()) {
          if (order.getLevel() == BundleItem.PurchaseLevel.Optional
              || (order.getLevel() == BundleItem.PurchaseLevel.Recommended
                  && (bundleItem.getLevel() == BundleItem.PurchaseLevel.Recommended
                      || bundleItem.getLevel() == BundleItem.PurchaseLevel.Mandatory))
              || (order.getLevel() == BundleItem.PurchaseLevel.Mandatory
                  && bundleItem.getLevel() == BundleItem.PurchaseLevel.Mandatory)) {
            selectedItems.add(bundleItem);
          }
        }

        // Calculate total for each selected item in the bundle
        for (BundleItem bundleItem : selectedItems) {
          int quantityIndividual = bundleItem.getQuantity();
          double itemPrice = bundleItem.getItem().getPrice();
          double discountAmount = (selectedItems.size() >= 2) ? itemPrice * ((GradeBundle) itemInv).getDiscount() / 100
              : 0;
          double finalItemPrice = quantityInitial * quantityIndividual * (itemPrice - discountAmount);
          totalPrice += finalItemPrice;

          // Add individual item details to the order items list
          TOOrderItems itemForList = new TOOrderItems(Integer.toString(quantityInitial * quantityIndividual),
              bundleItem.getItem().getName(), itemName, Double.toString(itemPrice),
              discountAmount != 0 ? Double.toString(-discountAmount) : "");
          itemListFinal.add(itemForList);
        }

      } else {
        // Handle individual items
        Item individualItem = (Item) itemInv;
        double itemPrice = individualItem.getPrice();
        double finalItemPrice = itemPrice * quantityInitial;
        totalPrice += finalItemPrice;

        // Add individual item details to the order items list
        TOOrderItems itemForList = new TOOrderItems(Integer.toString(quantityInitial), itemName, null,
            Double.toString(itemPrice), "");
        itemListFinal.add(itemForList);
      }
    }

    // Round total price to two decimal places
    totalPrice = Math.round(totalPrice * 100) / 100.0;

    // Return the TOOrder object with all collected information
    return new TOOrder(parentEmail, studentName, statusString, orderNumber, date, levelString, authorizationCode,
        penaltyAuthorizationCode, totalPrice, itemListFinal);

  }

  /**
   * This method allows the student to pickup the order if it is in the prepared
   * state.
   *
   * @return A message indicating the success or failure of the order pickup.
   *         Returns an empty string if order was successfully picked up. Returns
   *         an appropriate error message if order is not prepared indicating the
   *         order is not in the right state.
   *
   * @author Remy Laurendeau
   */
  public static String pickupOrder(int orderNumber) {
    Order order = Order.getWithNumber(orderNumber);

    if (order == null) {
      return "Order " + orderNumber + " does not exist";
    }

    try {
      order.pickupOrder();
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (Exception e) {
      return e.getMessage();
    }

    return "";

  }

  /**
   * This method allows the view to get all the orders, items in each order and
   * their respective information.
   *
   * @return A list of Order Transfer objects with all the necessary information
   *         for the view. Returns a list of all order in a appropriate format for
   *         the view with all the information needed
   *
   * @author Remy Laurendeau
   */
  public static List<TOOrder> viewOrders() {

    List<TOOrder> orderList = new ArrayList<TOOrder>();

    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();

    // Iterating through all orders
    for (Order order : coolSupplies.getOrders()) {
      int number = order.getNumber();
      TOOrder orderWrapper = viewOrder(number);
      orderList.add(orderWrapper);
    }

    return orderList;
  }

  /**
   * This method starts a school year for an order in the CoolSupplies system. If
   * the school year is successfully started, the state of the order is changed
   * depending on its current state. If the current state is "Started", the state
   * is changed to "Penalized". If the current state is "Paid", the state is
   * changed to "Prepared".
   *
   * @param orderNumber The number of the order to start the school year for. The
   *                    order must exist in the system and have the status of
   *                    "Started" or "Paid".
   *
   * @return A message indicating the success or failure of starting the school
   *         year. Returns an empty string if the school year was started
   *         successfully. Otherwise, returns a string indicating which parameter
   *         constraint was not respected.
   *
   * @author Logan Ma
   */
  public static String startSchoolYear(int orderNumber) {
    Order order = Order.getWithNumber(orderNumber);
    if (order == null) {
      return ("Order " + orderNumber + " does not exist");
    }

    try {
      order.startSchoolYear();
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (Exception e) {
      return e.getMessage();
    }

    return "";
  }


  public static List<TOOrderItems> viewOrderBundles(int orderNumber){
    // Retrieve the specific order by number
    Order order = Order.getWithNumber(orderNumber);
    if (order == null) {
      return null;
    }

    List<TOOrderItems> itemListFinal = new ArrayList<>();

    // Process each item in the order
    for (OrderItem orderItem : order.getOrderItems()) {
      int quantityInitial = orderItem.getQuantity();
      InventoryItem itemInv = orderItem.getItem();
      String itemName = itemInv.getName();

      if (itemInv instanceof GradeBundle) {
        // Handle bundles by filtering items based on the order's PurchaseLeveL
        TOOrderItems item = new TOOrderItems(Integer.toString(quantityInitial), itemName,((GradeBundle) itemInv).getGrade().getLevel(), "0", Integer.toString(((GradeBundle) itemInv).getDiscount()) );
        itemListFinal.add(item);
          }
        }
    return itemListFinal;

  }

//____________________________________Helper Functions____________________________________

  /**
   * This helper method finds a grade bundle in the system by a specified item
   * with a quantity.
   *
   * @param quantity The quantity of the item in the order.
   * @param itemName The name of the item for which we are looking for the bundle.
   *
   * @return The grade bundle that contains the item with the same quantity
   *         Returns the bundle that contains the item with the same quantity.
   *         Otherwise, returns null as no bundle contains the item with the same
   *         quantity.
   *
   * @author Remy Laurendeau
   */
  private static GradeBundle getGradeBundleWithItem(int quantity, String itemName) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (GradeBundle bundle : coolSupplies.getBundles()) {
      for (BundleItem item : bundle.getBundleItems()) {
        if (item.getQuantity() == quantity && item.getItem().getName().equals(itemName)) {
          return bundle;
        }
      }
    }
    return null;
  }

  /**
   * This helper method finds an item in the system by their name.
   *
   * @param itemName The name of the searched item.
   *
   * @return The item with the specified name Returns the item with the specified
   *         name. Otherwise, returns null as no item has that name.
   *
   * @author Remy Laurendeau
   */
  private static Item getItemByName(String itemName) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (Item item : coolSupplies.getItems()) {
      if (item.getName().equals(itemName)) {
        return item;
      }
    }
    return null;
  }

  private static String camelCaseToLowerWithSpaces(String string) {
    Character firstChar = string.charAt(0);
    String newString = string.replaceAll("(?=[A-Z])", " ").toLowerCase();
    if (firstChar >= 'A' && firstChar <= 'Z') {
      return newString.substring(1);
    } else {
      return newString;
    }
  }
}
