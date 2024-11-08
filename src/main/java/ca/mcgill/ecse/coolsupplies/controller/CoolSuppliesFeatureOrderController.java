package ca.mcgill.ecse.coolsupplies.controller;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication.getCoolSupplies;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.BundleItem;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Grade;
import ca.mcgill.ecse.coolsupplies.model.GradeBundle;
import ca.mcgill.ecse.coolsupplies.model.Item;
import ca.mcgill.ecse.coolsupplies.model.BundleItem.PurchaseLevel;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.GradeBundle;
import ca.mcgill.ecse.coolsupplies.model.Item;
import ca.mcgill.ecse.coolsupplies.model.Order;
import ca.mcgill.ecse.coolsupplies.model.OrderItem;
import ca.mcgill.ecse.coolsupplies.model.Student;
import ca.mcgill.ecse.coolsupplies.model.Item;
import ca.mcgill.ecse.coolsupplies.model.InventoryItem;
import ca.mcgill.ecse.coolsupplies.model.OrderItem;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;

public class CoolSuppliesFeatureOrderController {

	/**
	 * This method updates an order with a new purchase level and student.
	 * It verifies that the order exists, is in the "Started" state,
	 * that the purchase level is valid, and that the student is associated with the
	 * same parent as the order. If any of these conditions are not met, it returns an error message on the
	 * form of a string.
	 * @param orderNumber       The unique identifier for the order to be updated.
	 * @param purchaseLevelString The desired purchase level ("Mandatory", "Recommended" or "Optional")
	 * @param studentName       The name of the student to be assigned to the order, which must
	 *                          exist in the system and be a child of the order's parent.
	 * @return A message indicating the success or failure of the update and the reason why it fails if that's the case.
	 *         Returns an empty string if the order is successfully updated.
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

		String status = order.getStatus().name();
		if (!status.equals("Started")) {
			return "Cannot update a " + camelCaseToLowerWithSpaces(status) + " order";
		}

		Student student = Student.getWithName(studentName);
		if (student == null) {
			return "Student " + studentName + " does not exist.";
		}

		if (!student.getParent().equals(order.getParent())) {
			return "Student " + studentName + " is not a child of the parent " + order.getParent().getEmail() + ".";
		}

		try {
			order.setStudent(student);
			order.setLevel(purchaseLevel);
			CoolSuppliesPersistence.save();
		} catch (RuntimeException e) {
			return e.getMessage();
		}

		return "";
	}

	/**
	 * This method allows a user to add an item to an existing order, provided the order
	 * is in the "Started" state. The method checks if the item exists in inventory and
	 * validates the specified quantity before adding the item to the order.
	 *
	 * @param orderNumber The unique identifier of the order to which the item will be added.
	 *                    The order must exist in the system.
	 * @param itemName    The name of the inventory item to be added to the order.
	 *                    The item must exist in the inventory.
	 * @param quantity    The quantity of the item to be added. This value must be greater than 0.
	 * @return An empty string if the item was successfully added to the order.
	 *         Otherwise, returns a message indicating why the item could not be added,
	 *         such as if the order is not in the "Started" state, the item already exists
	 *         in the order, or the quantity is invalid.
	 *
	 * @author Clara Stirling
	 */
	public static String addItemToOrder(int orderNumber, String itemName, int quantity) {
		// Find the order
		Order order = Order.getWithNumber(orderNumber);
		if (order == null) {
			return String.format("Order %d does not exist", orderNumber);
		}

		// Check if the order is in 'Started' state
		String status = order.getStatus().name();
		if (!status.equals("Started")){
			return String.format("Cannot add items to a %s order", camelCaseToLowerWithSpaces(status));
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

		CoolSupplies coolSupplies = getCoolSupplies();
														// instance

		// Step 7: Create and add the new OrderItem
		try {
			OrderItem newOrderItem = new OrderItem(quantity, coolSupplies, order, item);
			order.addOrderItem(newOrderItem);
			CoolSuppliesPersistence.save();
		} catch (RuntimeException e) {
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

		String status = order.getStatus().name();
		// Check that the order has the status of "Started"
		if (!status.equals("Started")) {
			return "Cannot update items in a " + camelCaseToLowerWithSpaces(status) + " order";
		}

		// Check that the quantity given is greater than 0
		if (newQuantity <= 0) {
			return "Quantity must be greater than 0.";
		}

		// Search for the OrderItem corresponding with the given itemName
		for (OrderItem orderItem : order.getOrderItems()) {
			if (orderItem.getItem() == inventoryItem) {
				try {
					orderItem.setQuantity(newQuantity);
					CoolSuppliesPersistence.save();
				} catch (RuntimeException e) {
					return e.getMessage();
				}
				return "";
			}
		}

		// The given item wasn't found in the given order
		return "Item " + itemName + " does not exist in the order " + orderNumber + ".";
	}

	/**
	 * This method deletes an item from an existing order in the CoolSupplies system.
	 *
	 * @param itemName   The name of the item to be deleted. It must refer to
	 *                   an existing item in the specified order.
	 * @param orderNumber The number of the order from which the item will be
	 *                    deleted. The order must exist in the system and be
	 *                    in the "Started" state.
	 * @return A message indicating the success or failure of the deletion.
	 *         Returns an empty string if the item was deleted successfully.
	 *         Otherwise, returns a string indicating which parameter constraint
	 *         was not respected.
	 * @author Panayiotis Saropoulos
	 */
	public static String deleteItemFromOrder( String itemName, int orderNumber) {
		// Retrieve the order by its number
		Order order = Order.getWithNumber(orderNumber);
		if (order == null) {
			return "Order " + orderNumber + " does not exist";
		}
	
		// Check if the order is in the "Started" state
		String status = order.getStatus().name();
		if (!status.equals("Started")) {
			return "Cannot delete items from a " + camelCaseToLowerWithSpaces(status) + " order";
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
	
		// Delete the OrderItem
		try {
			orderItem.delete();
			CoolSuppliesPersistence.save();
		} catch (RuntimeException e) {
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
		
		// Checking order is in the right status
		String status = order.getStatus().name();
		if (!status.equals("Penalized")) {
			return "Cannot pay penalty for a " + camelCaseToLowerWithSpaces(status) + " order";
		}

		// Checking that the penalty and order codes are right
		if (code.isEmpty()) {
			
			return "Penalty authorization code is invalid";
		}

		if ( authCode.isEmpty()) {
			return "Authorization code is invalid";
		}

		// Paying for the order
		try {
			order.payOrderWithPenalty();
			order.setAuthorizationCode(authCode);
			order.setPenaltyAuthorizationCode(code);
			CoolSuppliesPersistence.save();
		} catch (RuntimeException e) {
			return e.getMessage();
		}
		return null;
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
		
		// Wrong input
		if (authorizationCode == "") {
			return "Authorization code is invalid";
		}

		// Wrong State
		String status = order.getStatus().name();
		
		if (status.equals("Paid")) {
			return "The order is already paid";
		}
		
		if (!status.equals("Started")) { // if status is not Paid or Started
			return "Cannot pay for a " + camelCaseToLowerWithSpaces(status) + " order";
		}
		
		if (order.numberOfOrderItems() == 0) {
			return "Order "+ orderNumber +" has no items";
		}
		
		try {
			order.payForOrder();
			order.setAuthorizationCode(authorizationCode);
			CoolSuppliesPersistence.save();
		} catch (RuntimeException e) {
			return e.getMessage();
		}
		return "";
	}

	/**
	 * This method allows the user to cancel an order if it is in a cancellable state
	 * (either "Started" or "Paid"). If the cancellation is successful, the order is
	 * deleted from the system.
	 *
	 * @param orderNumber The unique identifier of the order that will be canceled.
	 *                    The order must exist in the system.
	 * @return An empty string if the order was successfully canceled. Otherwise,
	 *         returns a message indicating why the order could not be canceled,
	 *         such as if the order does not exist or is in a non-cancellable state.
	 *
	 *
	 * This method will only cancel orders that are either in the "Started" or "Paid"
	 * status. If the status is different, an error message will be returned.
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
			CoolSuppliesPersistence.save();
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
	public static TOOrder viewOrder(int orderNumber) { //must handle levels

		Order order = Order.getWithNumber(orderNumber); // Retrieve specific order, if not null
		
		if (order == null) {
			return null;
		}

		// Retrieve information from the order object
		// parent, student, status, number, date, level, authorization codes

		String parentEmail = order.getParent().getEmail();
		String studentName = order.getStudent().getName();
		Order.Status status = order.getStatus();
		String statusString = "";

		if (status == Order.Status.Started) {
			statusString = "Started";
		} else if (status == Order.Status.Paid) {
			statusString = "Paid";
		} else if (status == Order.Status.Penalized) {
			statusString = "Penalized";
		} else if (status == Order.Status.Prepared) {
			statusString = "Prepared";
		} else if (status == Order.Status.PickedUp) {
			statusString = "PickedUp";
		} 
		
		String date = order.getDate().toString();
		PurchaseLevel level = order.getLevel(); // { Mandatory, Recommended, Optional }
		String levelString = "";
		
		if (level == PurchaseLevel.Mandatory) {
			levelString = "Mandatory";
		} else if (level == PurchaseLevel.Recommended) {
			levelString = "Recommended";
		} else if (level == PurchaseLevel.Optional) {
			levelString = "Optional";
		}
		
		String authorizationCode = order.getAuthorizationCode();
		String penaltyAuthorizationCode = order.getPenaltyAuthorizationCode();

		// Individual items + items in bundles including their *prices and deducted
		// discounts*, and
		// total price

		double totalPrice = 0; // total price accumulator

		List<TOOrderItems> itemListFinal = new ArrayList<>(); 

		// Traverse order items to create TOOrderItems
		for (OrderItem item : order.getOrderItems()) {
			int quantityInitial = item.getQuantity(); // Quantity of item/bundle
			
			InventoryItem itemInv = item.getItem() ;
			
			String name = itemInv.getName(); // Name of item/bundle
			
			// Now we determine the type of the item (i.e. GradeBundle or Item)
			if (itemInv instanceof GradeBundle) {
				// retrieve the list of items from bundle
				List<BundleItem> allItems = ((GradeBundle) itemInv).getBundleItems();
				List<BundleItem> selectedItems = new ArrayList<BundleItem>();
				for (BundleItem selectedItem: allItems) {
					if (order.getLevel().equals(BundleItem.PurchaseLevel.Optional)) {
						selectedItems = allItems;
						break;
					}
					if (order.getLevel().equals(BundleItem.PurchaseLevel.Recommended) && (
							selectedItem.getLevel().equals(BundleItem.PurchaseLevel.Recommended) ||
							selectedItem.getLevel().equals(BundleItem.PurchaseLevel.Mandatory))){
						selectedItems.add(selectedItem);
						
					}
					
					if (order.getLevel().equals(BundleItem.PurchaseLevel.Mandatory) && 
							selectedItem.getLevel().equals(BundleItem.PurchaseLevel.Mandatory)) {
						selectedItems.add(selectedItem);
					}
				}
				for (BundleItem individualItem: selectedItems) { //iterate through each item
					int quantityIndividual = individualItem.getQuantity();
					int price = individualItem.getItem().getPrice();
					String name2 = individualItem.getItem().getName();
					float discount = 0;
					if (selectedItems.size() >=2) {
						discount = ((GradeBundle) itemInv).getDiscount();
						discount = (-1) * price * discount/100;
						totalPrice += quantityInitial*quantityIndividual*(price + discount);
					} else {
						totalPrice += price*quantityInitial*quantityIndividual;
					}
					
					TOOrderItems itemForList;
					
					if (discount == 0) {
						itemForList = new TOOrderItems((quantityInitial*quantityIndividual)+"", name2, name, price+"","");
					} else {
						itemForList = new TOOrderItems((quantityInitial*quantityIndividual)+"", name2, name, price+"", discount+"");
					}
					
					itemListFinal.add(itemForList);
				}
				
			} else {
				Item itemType = getItemByName(name);
				int price = itemType.getPrice();
				// Create object
				TOOrderItems itemForList = new TOOrderItems(quantityInitial+"", name, null, price+"", null);
				// Add object to list
				itemListFinal.add(itemForList); // else add to final list
				totalPrice += price*quantityInitial; // add item to total price
			}
		}

			
		totalPrice = totalPrice * 100;
		totalPrice = Math.round(totalPrice);
		totalPrice = totalPrice/100;
		return new TOOrder(parentEmail, studentName, statusString, orderNumber, date, levelString, authorizationCode,
				penaltyAuthorizationCode, totalPrice, itemListFinal);

	}
	
	
	/**
	 * This method allows the student to pickup the order if it is in the prepared state.
	 *
	 * @return A message indicating the success or failure of the order pickup.
	 *         Returns an empty string if order was successfully picked up.
	 *         Returns an appropriate error message if order is not prepared indicating the order
	 *         is not in the right state. 
	 *
	 * @author Remy Laurendeau
	 */
	public static String pickupOrder(int orderNumber) {
		Order order = Order.getWithNumber(orderNumber);
		
		if (order == null) {
			return "Order " + orderNumber + " does not exist";
		}

		if (order.getStatus() != Order.Status.Prepared && order.getStatus() != Order.Status.PickedUp) {
			return "Cannot pickup a " + camelCaseToLowerWithSpaces(order.getStatus().name()) + " order";
		}
		
		if (order.getStatus() == Order.Status.PickedUp) {
			return "The order is already picked up";
		}
		

		order.pickupOrder();
		CoolSuppliesPersistence.save();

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
		
		//Iterating through all orders
		for (Order order: coolSupplies.getOrders()) {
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

		boolean wasProcessed = order.startSchoolYear();
		if (!wasProcessed) {
			return "The school year has already been started";
		}

		CoolSuppliesPersistence.save();
		return "";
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
