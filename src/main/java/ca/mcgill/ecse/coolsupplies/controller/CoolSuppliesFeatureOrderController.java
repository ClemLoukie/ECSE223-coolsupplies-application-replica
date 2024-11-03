package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.BundleItem;
import ca.mcgill.ecse.coolsupplies.model.BundleItem.PurchaseLevel;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.GradeBundle;
import ca.mcgill.ecse.coolsupplies.model.Item;
import ca.mcgill.ecse.coolsupplies.model.Order;
import ca.mcgill.ecse.coolsupplies.model.OrderItem;
import ca.mcgill.ecse.coolsupplies.model.InventoryItem;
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

	public static String cancelOrder() {
		return null;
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
		String date = order.getDate().toString();
		PurchaseLevel level = order.getLevel();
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

			TOOrderItems itemForList = new TOOrderItems(quantity, name, bundleName, price, 0);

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
						orderItem.getGradeBundleName(), orderItem.getPrice(), 0));
			}

		}

		return new TOOrder(parentEmail, studentName, status, orderNumber, date, level, authorizationCode,
				penaltyAuthorizationCode, totalPrice, itemListFinal);

	}

	public static String viewOrders() {
		return null;
	}

	public static String startSchoolYear() {
		return null;
	}

	// ------------------ Helper Functions ---------------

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

	// Remy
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
