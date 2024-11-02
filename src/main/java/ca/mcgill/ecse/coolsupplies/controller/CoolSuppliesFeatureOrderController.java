package ca.mcgill.ecse.coolsupplies.controller;

import ca.mcgill.ecse.coolsupplies.model.BundleItem;
import ca.mcgill.ecse.coolsupplies.model.BundleItem.PurchaseLevel;
import ca.mcgill.ecse.coolsupplies.model.Order;
import ca.mcgill.ecse.coolsupplies.model.Student;


public class CoolSuppliesFeatureOrderController {
    /**
     * @author Maxime Courchesne
     */
    public static String updateOrder(int orderNumber, PurchaseLevel purchaseLevel, String studentName) {
        Order order = Order.getWithNumber(orderNumber);
        if (order == null) {
            return "Order " + orderNumber + " does not exist";
        }
        if (order.getStatus() != Order.Status.Started) {
            return "Cannot update a " + order.getStatus().name().toLowerCase() + " order";
        }
        Student student = Student.getWithName(studentName);
        if (student == null) {
            return "Student " + studentName + " does not exist";
        }
        if (!student.getParent().equals(order.getParent())) {
            return "Student " + studentName + " is not a child of the parent " + order.getParent().getEmail() + ".";
        }
        if (purchaseLevel == null) {
            return "Purchase level " + purchaseLevel + " does not exist.";
        }

        return "";
    }

    public static String addItemToOrder() {
        return null;
    }
    public static String updateQuantityOfItemInOrder() {
        return null;
    }
    public static String deleteItemFromOrder() {return null;}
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
