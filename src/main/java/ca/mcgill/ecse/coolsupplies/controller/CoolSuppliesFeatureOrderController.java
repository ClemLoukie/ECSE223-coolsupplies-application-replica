package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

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

import static ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication.getCoolSupplies;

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

		order.setStudent(student);
		order.setLevel(purchaseLevel);

		return "";
	}

	/**
	 * @author Clara Stirling
	 */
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

		CoolSupplies coolSupplies = getCoolSupplies(); // Assuming a method to retrieve the current CoolSupplies
														// instance

		// Step 7: Create and add the new OrderItem
		OrderItem newOrderItem = new OrderItem(quantity, coolSupplies, order, item);
		order.addOrderItem(newOrderItem);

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
		if (order.getStatus() != Order.Status.Started) {
			return "Cannot delete items from a " + order.getStatus().name().toLowerCase() + " order";
		}
	
		// Retrieve the item by its name
		InventoryItem item = InventoryItem.getWithName(itemName);
		if (item == null) {
			return "Item " + itemName + " does not exist";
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
			return "Item " + itemName + " does not exist in order " + orderNumber;
		}
	
		// Delete the OrderItem
		orderItem.delete();
	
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
		Order.Status orderStatus = order.getStatus();
		if (orderStatus != Order.Status.Penalized) {
			return "Cannot pay for a " + orderStatus + " order";
		}

		String orderCode = order.getPenaltyAuthorizationCode();
		String orderAuthCode = order.getAuthorizationCode();

		// Checking that the penalty and order codes are right
		if (code != orderCode) {
			return "Penalty authorization code is invalid";
		}

		if (authCode != orderAuthCode) {
			return "Authorization code is invalid";
		}

		// Paying for the order
		order.payOrderWithPenalty();
		return null;
	}

	/**
	 * Processes payment for an order with the specified order number and
	 * authorization code.
	 * 
	 * @author Clementine Ruiz
	 * 
	 * @param orderNumber       The unique number identifying the order to be paid.
	 * @param authorizationCode The authorization Code required to complete the
	 *                          purchase.
	 * 
	 * @return A message indicating the result of the payment attempt. An empty
	 *         message if attempt is successful.
	 */
	public static String payForOrder(int orderNumber, int authorizationCode) {
		Order order = Order.getWithNumber(orderNumber); // Get our order

		// Non existent order number
		if (order == null) {
			return "Order " + orderNumber + " does not exist";
		}
		
		// Wrong input
		if (Integer.parseInt(order.getAuthorizationCode()) != authorizationCode) {
			return "Authorization code is invalid";
		}

		// Wrong State
		if (order.getStatus() == Order.Status.Penalized) {
			return "Cannot pay for a penalized order";
		}
		if (order.getStatus() == Order.Status.Paid) {
			return "The order is already paid";
		}
		if (order.getStatus() == Order.Status.Prepared) {
			return "Cannot pay for a prepared order";
		}
		if (order.getStatus() == Order.Status.PickedUp) {
			return "Cannot pay for a picked up order";
		}
		
		order.payForOrder();
		return "";
	}

	/**
	 * @author Clara Stirling
	 */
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
	public static TOOrder viewOrder(int orderNumber) {

		Order order = Order.getWithNumber(orderNumber); // Retrieve specific order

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

		// Individual items and items in bundles including their *prices and deducted
		// discounts*, and
		// total price

		double totalPrice = 0;

		List<TOOrderItems> itemListBundled = new ArrayList<>(); // We assume no bundles directly given
		List<TOOrderItems> itemListFinal = new ArrayList<>(); // We assume no bundles directly given
		List<String> bundleList = new ArrayList<>();

		// Traverse order items to create TOOrderItems
		for (OrderItem item : order.getOrderItems()) {

			int quantity = item.getQuantity(); // Quantity of item
			String name = item.getItem().getName(); // Name of item
			int price = item.getItem().getPrice(); // ((Item) inventoryItem)

			GradeBundle gradeBundle = getGradeBundleWithItem(quantity, name); // get GradeBundle for name
			String bundleName = null;

			if (gradeBundle != null) {
				bundleName = gradeBundle.getName(); // ((InventoryItem) gradeBundleName)
				bundleList.add(bundleName);
			}

			TOOrderItems itemForList = new TOOrderItems(quantity+"", name, bundleName, price+"", "0");

			if (gradeBundle != null) {
				itemListBundled.add(itemForList); // if item is part of bundle add to temporary list for discount check
			} else {
				itemListFinal.add(itemForList); // else add to final list
				totalPrice += price;
			}

		}

		// Traverse items to define discount
		for (TOOrderItems orderItem : itemListBundled) {

			int itemPrice = Integer.valueOf(orderItem.getPrice());

			if (Collections.frequency(bundleList, orderItem.getGradeBundleName()) > 1) { // Checking if bundle name of
																							// item appears more than 1
																							// in the list (we will
																							// apply a discount then)
				int quantity = Integer.valueOf(orderItem.getQuantity());
				String itemName = orderItem.getItemName();
				GradeBundle gradeBundle = getGradeBundleWithItem(quantity, itemName);
				int discount = gradeBundle.getDiscount();

				double itemDiscount = itemPrice * discount / (-100);
				totalPrice += itemPrice + itemDiscount; // Calculating total order price too with the discount

				itemListFinal.add(new TOOrderItems(orderItem.getQuantity(), orderItem.getItemName(),
						orderItem.getGradeBundleName(), orderItem.getPrice(), Double.toString(itemDiscount)));
			} else {
				totalPrice += itemPrice;
				itemListFinal.add(new TOOrderItems(orderItem.getQuantity(), orderItem.getItemName(),
						orderItem.getGradeBundleName(), orderItem.getPrice(), "0"));
			}

		}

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
			return "Cannot pickup a " + order.getStatus().name().toLowerCase() + " order";
		}
		
		if (order.getStatus() == Order.Status.PickedUp) {
			return "The order is already picked up";
		}
		

		order.pickupOrder();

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

		List<TOOrder> orderList = new ArrayList<>();
		List<TOOrderItems> orderItemsListNoDiscount = new ArrayList<>(); // Creating a first list to create TOOrderItem
		// without the discount as we will not know
		// yet if
		// more than 1 item form one bundle appear
		// more than once (and therefore a discount
		// needs to be applied)
		List<TOOrderItems> orderItemsList = new ArrayList<>();

		List<String> gradeBundleNames = new ArrayList<>(); // This is to keep track of the bundle names of the items in
		// the order (we use it to then know how many items of a
		// bundle appear
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();

		// Iterating through all orders
		for (Order order : coolSupplies.getOrders()) {

			double totalOrderPrice = 0;

			// First loop through the orderItems, well get all the info needed except
			// discount that we will calculate in the second loop
			for (OrderItem orderItem : order.getOrderItems()) {
				int quantity = orderItem.getQuantity();
				String itemName = orderItem.getItem().getName();

				GradeBundle gradeBundle = getGradeBundleWithItem(quantity, itemName); // Getting grade bundle of item
				// using the quantity and item
				// name
				String gradeBundleName = null;
				if (gradeBundle != null) {
					gradeBundleName = gradeBundle.getName();
					gradeBundleNames.add(gradeBundleName); // Adding bundle name to the list (if there are more than 1
					// item from that Bundle in the order, there will be
					// multiple occurrences of that bundle name in the list)
				}

				Item item = getItemByName(itemName);
				orderItemsListNoDiscount.add(new TOOrderItems(Integer.toString(orderItem.getQuantity()),
						orderItem.getItem().getName(), gradeBundleName, Integer.toString(item.getPrice()), null));
			}

			// Second loop, checking if orderItem bundle appears more than once to set the
			// discount
			for (TOOrderItems orderItem : orderItemsListNoDiscount) {
				int itemPrice = Integer.valueOf(orderItem.getPrice());

				if (Collections.frequency(gradeBundleNames, orderItem.getGradeBundleName()) > 1) { // Checking if bundle
					// name of item
					// appears more than
					// 1 in the list (we
					// will apply a
					// discount then)
					int quantity = Integer.valueOf(orderItem.getQuantity());
					String itemName = orderItem.getItemName();
					GradeBundle gradeBundle = getGradeBundleWithItem(quantity, itemName);
					int discount = gradeBundle.getDiscount();
					double itemDiscount = itemPrice * discount / (-100);

					totalOrderPrice += itemPrice + itemDiscount; // Calculating total order price with the discount

					orderItemsList.add(new TOOrderItems(orderItem.getQuantity(), orderItem.getItemName(),
							orderItem.getGradeBundleName(), orderItem.getPrice(), Double.toString(itemDiscount)));
				} else {
					totalOrderPrice += itemPrice; // Calculating total order price too without the discount
					// Adding the
					orderItemsList.add(new TOOrderItems(orderItem.getQuantity(), orderItem.getItemName(),
							orderItem.getGradeBundleName(), orderItem.getPrice(), null));
				}

			}

			// Adding final TOOrder objects to the final list
			orderList.add(new TOOrder(order.getParent().getEmail(), order.getStudent().getName(),
					order.getStatusFullName(), order.getNumber(), order.getDate().toString(), order.getLevel().name(),
					order.getAuthorizationCode(), order.getPenaltyAuthorizationCode(), totalOrderPrice,
					orderItemsList));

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
}
