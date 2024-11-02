package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.BundleItem;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Grade;
import ca.mcgill.ecse.coolsupplies.model.GradeBundle;
import ca.mcgill.ecse.coolsupplies.model.Item;
import ca.mcgill.ecse.coolsupplies.model.BundleItem.PurchaseLevel;
import ca.mcgill.ecse.coolsupplies.model.Order;
import ca.mcgill.ecse.coolsupplies.model.OrderItem;
import ca.mcgill.ecse.coolsupplies.model.Student;


public class CoolSuppliesFeatureOrderController {
    public static String updateOrder() {
        return null;
    }

    public static String addItemToOrder() {
        return null;
    }
    public static String updateQuantityOfItemInOrder() {
        return null;
    }
    public static String deleteItemFromOrder() {return null;}
    
    
    
    public static String payForOrder(int orderNumber) {
    	
    	return null;
    }
    
    /**
     * @author Remy Laurendeau
     */
    public static String payPenaltyForOrder(int orderNumber, String code, String authCode) {
		Order order = Order.getWithNumber(orderNumber);
    	
    	if (order == null){
            return "Order " + orderNumber + " does not exist";
        }
    	
    	Order.Status orderStatus = order.getStatus();
    	if (orderStatus != Order.Status.Penalized) {
            return "Cannot pay for a " + orderStatus + " order";
        }
    	
    	String orderCode = order.getPenaltyAuthorizationCode();
    	String orderAuthCode = order.getAuthorizationCode();
    	
    	if (code != orderCode) {
    		return "Penalty authorization code is invalid";
    	}
    	
    	if (authCode != orderAuthCode) {
    		return "Authorization code is invalid";
    	}
    	
    	order.payOrderWithPenalty();
        return null;
    }
    
    
    
    
    
    
    public static String cancelOrder() {
        return null;
    }
    
    
    public static String viewOrder() {
    	return null;	
    }
    
    
    
    
    
    /**
     * @author Remy Laurendeau
     */
    public static List<TOOrder> viewOrders() {
    	
    	List<TOOrder> orderList = new ArrayList<>();
    	List<TOOrderItems> orderItemsListNoDiscount = new ArrayList<>(); // Creating a first list to create TOOrderItem without the discount as we will not know yet if
    																	// more than 1 item form one bundle appear more than once (and therefore a discount needs to be applied)
    	List<TOOrderItems> orderItemsList = new ArrayList<>();
    	
    	List<String> gradeBundleNames = new ArrayList<>(); // This is to keep track of the bundle names of the items in the order (we use it to then know how many items of a bundle appear
  	  	CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
  	  	
  	  	
  	  	// Iterating through all orders
  	  	for (Order order : coolSupplies.getOrders()) {
  	  		
  	  		double totalOrderPrice = 0;
  	  		
  	  		// First loop through the orderItems, well get all the info needed except discount that we will calculate in the second loop
  	  		for (OrderItem orderItem: order.getOrderItems()) {
  	  			int quantity = orderItem.getQuantity();
  	  			String itemName = orderItem.getItem().getName();
  	  			
  	  			GradeBundle gradeBundle = getGradeBundleWithItem(quantity, itemName); // Getting grade bundle of item using the quantity and item name
  	  			String gradeBundleName = null; 
  	  			if (gradeBundle != null) {
  	  				gradeBundleName = gradeBundle.getName();
  	  				gradeBundleNames.add(gradeBundleName); // Adding bundle name to the list (if there are more than 1 item from that Bundle in the order, there will be
  	  													   // multiple occurrences of that bundle name in the list)
  	  			} 
  	  			
  	  			Item item = getItemByName(itemName);
  	  			orderItemsListNoDiscount.add(new TOOrderItems(Integer.toString(orderItem.getQuantity()), orderItem.getItem().getName(), gradeBundleName, Integer.toString(item.getPrice()), null));
  	  		}
  	  		
  	  		
  	  		// Second loop, checking if orderItem bundle appears more than once to set the discount
  	  		for (TOOrderItems orderItem: orderItemsListNoDiscount) {
  	  			int itemPrice = Integer.valueOf(orderItem.getPrice());
  	  			
  	  			if (Collections.frequency(gradeBundleNames, orderItem.getGradeBundleName()) > 1) { // Checking if bundle name of item appears more than 1 in the list (we will apply a discount then)
  	  				int quantity = Integer.valueOf(orderItem.getQuantity());
  	  				String itemName = orderItem.getItemName();
  	  				GradeBundle gradeBundle = getGradeBundleWithItem(quantity, itemName);
  	  				int discount = gradeBundle.getDiscount();
  	  				double itemDiscount = itemPrice * discount/(-100);
  	  				
  	  				totalOrderPrice += itemPrice + itemDiscount; //Calculating total order price too with the discount
  	  				
  	  				orderItemsList.add(new TOOrderItems(orderItem.getQuantity(), orderItem.getItemName(), orderItem.getGradeBundleName(), orderItem.getPrice(), Double.toString(itemDiscount)));
  	  			}
  	  			else {
  	  				totalOrderPrice += itemPrice;
  	  				orderItemsList.add(new TOOrderItems(orderItem.getQuantity(), orderItem.getItemName(), orderItem.getGradeBundleName(), orderItem.getPrice(), null));
  	  			}
  	  				
  	  		}
  	 
  	  		orderList.add(new TOOrder(order.getParent().getEmail(), order.getStudent().getName(), order.getStatusFullName(), order.getNumber(), order.getDate().toString(), order.getLevel().name(), order.getAuthorizationCode(), order.getPenaltyAuthorizationCode(), totalOrderPrice, orderItemsList));
  	  	
  	  	}
  	  	
  	  	return orderList;
    
    }
    
    
    
    
    
    
    public static String startSchoolYear() {
        return null;
    }







//____________________________________Helper Functions____________________________________

private static GradeBundle getGradeBundleWithItem(int quantity, String itemName) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (GradeBundle bundle : coolSupplies.getBundles()) {
      for (BundleItem item: bundle.getBundleItems()) {
    	  if (item.getQuantity() == quantity && item.getItem().getName().equals(itemName)) {
    		  return bundle;
    	  }
      }
    }
    return null;
}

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
