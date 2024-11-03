package ca.mcgill.ecse.coolsupplies.controller;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.BundleItem;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Grade;
import ca.mcgill.ecse.coolsupplies.model.GradeBundle;
import ca.mcgill.ecse.coolsupplies.model.InventoryItem;
import ca.mcgill.ecse.coolsupplies.model.Item;
import ca.mcgill.ecse.coolsupplies.model.BundleItem.PurchaseLevel;
import ca.mcgill.ecse.coolsupplies.model.Order;
import ca.mcgill.ecse.coolsupplies.model.OrderItem;
import ca.mcgill.ecse.coolsupplies.model.Student;

/**
 * @author Maxime Courchesne
 */
public class CoolSuppliesFeatureOrderController {
  public static String updateOrder(int orderNumber, PurchaseLevel purchaseLevel, String studentName) {
    Order order = Order.getWithNumber(orderNumber);
    if (order.getStatus() != Order.Status.Started) {
      return "The order cannot be updated since it is not in the started state";
    }
    Student student = Student.getWithName(studentName);
    if (order == null) {
      return "Order not found";
    }
    if (student == null) {
      return "Student not found";
    }

    order.setLevel(purchaseLevel);
    order.setStudent(student);
    return "";
  }

  public static String addItemToOrder() {
    return null;
  }

  /**
   * This method updates the quantity of an existing item (can be a bundle) in
   * an order in the CoolSupplies system.
   *
   * @param itemName    The name of the item to update the quantity of. It
   *                    must refer to an existing item in an existing order.
   * @param newQuantity The new quantity of the item. It must be greater
   *                    than 0.
   * @param orderNumber The number of the order containing the item to be
   *                    updated. The order must already exist in the system
   *                    and have the status of "Started".
   * @return A message indicating the success or failure of the update.
   * Returns an empty string if the item quantity was updated successfully.
   * Otherwise, returns a string indicating which parameter constraint was not
   * respected.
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
      return "Order " + orderNumber + "does not exist";
    }

    Order.Status status = order.getStatus();
    // Check that the order has the status of "Started"
    if (status != Order.Status.Started) {
      return "Cannot update items in a " + status.name() + " order";
    }

    // Check that the quantity given is greater than 0
    if (newQuantity <= 0) {
      return "Quantity must be greater than 0.";
    }

    // Search for the OrderItem corresponding with the given itemName
    for (OrderItem orderItem : order.getOrderItems()) {
      if (orderItem.getItem() == inventoryItem) {
        orderItem.setQuantity(newQuantity);
        return "";
      }
    }

    // The given item wasn't found in the given order
    return "Item " + itemName + " does not exist in the order " + orderNumber + ".";
  }

  public static String deleteItemFromOrder() {
    return null;
  }

  public static String payForOrder() {
    return null;
  }

  public static String cancelOrder() {
    return null;
  }

  public static String viewOrder() {
    return null;
  }

  public static String viewOrders() {
    return null;
  }

  public static String startSchoolYear() {
    return null;
  }
}
