package ca.mcgill.ecse.coolsupplies.controller;

import ca.mcgill.ecse.coolsupplies.model.BundleItem;
import ca.mcgill.ecse.coolsupplies.model.BundleItem.PurchaseLevel;
import ca.mcgill.ecse.coolsupplies.model.Order;
import ca.mcgill.ecse.coolsupplies.model.Student;
import ca.mcgill.ecse.coolsupplies.model.Item;
import ca.mcgill.ecse.coolsupplies.model.InventoryItem;
import ca.mcgill.ecse.coolsupplies.model.OrderItem;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;

import static ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication.getCoolSupplies;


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
        if (order==null) {
            return "Order not found";
        }
        if (student==null) {
            return "Student not found";
        }

        order.setLevel(purchaseLevel);
        order.setStudent(student);
        return "";
    }

    public static String addItemToOrder(int orderNumber, String itemName, int quantity) {
        // Find the order
        Order order = Order.getWithNumber(orderNumber);
        if (order == null) {
            return String.format("Order %d does not exist", orderNumber);
        }

        // Check if the order is in 'Started' state
        if (order.getStatus() != Order.Status.Started) {
            return "Order must be in the 'Started' state to add items.";
        }

        // Find the item
        InventoryItem item = InventoryItem.getWithName(itemName);
        if (item == null) {
            return String.format("Item %s does not exist.", itemName);
        }

        // Validate quantity
        if (quantity <= 0) {
            return "Quantity must be greater than 0.";
        }

        // Check if the item already exists in the order
        for (OrderItem orderItem : order.getOrderItems()) {
            if (orderItem.getItem().equals(item)) {
                return String.format("Item %s already exists in the order %d.", itemName, orderNumber);
            }
        }

        CoolSupplies coolSupplies = getCoolSupplies(); // Assuming a method to retrieve the current CoolSupplies instance

        // Step 7: Create and add the new OrderItem
        OrderItem newOrderItem = new OrderItem(quantity, coolSupplies, order, item);
        order.addOrderItem(newOrderItem);

        return "";
    }    public static String updateQuantityOfItemInOrder() {
        return null;
    }
    public static String deleteItemFromOrder() {return null;}
    public static String payForOrder() {
        return null;
    }
    // Cancel an order
    public static String cancelOrder(int orderNumber) {
        // Find the order
        Order order = Order.getWithNumber(orderNumber);
        if (order == null) {
            return String.format("Order %d does not exist", orderNumber);
        }

        // Check if the order is in a cancellable state
        Order.Status status = order.getStatus();
        if (status == Order.Status.Penalized || status == Order.Status.Prepared || status == Order.Status.PickedUp) {
            return String.format("Cannot cancel a %s order", status.toString().toLowerCase());
        }

        for (OrderItem orderItem : order.getOrderItems()) {
            orderItem.delete(); // Assuming OrderItem has a delete method
        }

        // Now you can delete the order itself
        order.delete(); // Assuming Order has a delete method

        return "";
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
