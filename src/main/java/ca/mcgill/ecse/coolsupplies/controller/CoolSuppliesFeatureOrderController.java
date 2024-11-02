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

    boolean wasProcessed = order.startSchoolYear();
    if (!wasProcessed) {
      return "The school year has already been started";
    }

    return "";
  }
}
