package ca.mcgill.ecse.coolsupplies.controller;

import ca.mcgill.ecse.coolsupplies.model.BundleItem;
import ca.mcgill.ecse.coolsupplies.model.BundleItem.PurchaseLevel;
import ca.mcgill.ecse.coolsupplies.model.Order;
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

  public static String updateQuantityOfItemInOrder() {
    return null;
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

  /**
   * @author Logan Ma
   */
  public static String startSchoolYear(int orderNumber) {
    Order order = Order.getWithNumber(orderNumber);
    if (order == null) {
      return ("Order " + orderNumber + " does not exist");
    }

    boolean wasProcessed = order.startSchoolYear();
    if (!wasProcessed) {
      return "The school year has already been started";
    }

    return "";
  }
}
