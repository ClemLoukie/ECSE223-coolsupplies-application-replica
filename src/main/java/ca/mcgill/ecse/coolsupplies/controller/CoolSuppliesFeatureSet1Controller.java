package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.List;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Parent;

// How to return errors

public class CoolSuppliesFeatureSet1Controller {

	public static String updateAdmin(String password) {
		throw new UnsupportedOperationException("Not implemented yet.");
	}

	public static String addParent(String email, String password, String name, int phoneNumber) {
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Retrieve app
		
		Parent user = findParentByEmail(email);
		
		// Check errors in values
		
		//Email exists
		if (user != null) { // Do we need to check any other variable?
			throw new IllegalArgumentException("Error: A Parent with the same email already exists");
		}
		
		// Empty arguments for email or password
		if (password == null || password.trim().isEmpty() || email == null || email.trim().isEmpty()) {
	        throw new IllegalArgumentException("Error: Password cannot be empty");
	    }
		
		
		//Once all conditions have been checked add parent to coolsupplies list of parents
		Parent newParent = new Parent(email, password, name, phoneNumber, coolSupplies);
        coolSupplies.addParent(newParent);
        
        return " "; // what do we return? 
	}

	public static String updateParent(String email, String newPassword, String newName, int newPhoneNumber) {
		throw new UnsupportedOperationException("Not implemented yet.");
	}

	public static String deleteParent(String email) { // INCOMPLETE
		Parent user = findParentByEmail(email);
		
		if (user == null) { // for every method check if argument maps to existing variable
	        throw new IllegalArgumentException("Error: Parent with the specified email does not exist.");
	    }
		
	}

	public static TOParent getParent(String email) {
		Parent user = findParentByEmail(email);
	    if (user == null) {
	        throw new IllegalArgumentException("Error: Parent with the specified email does not exist.");
	    }
	    return new TOParent(user.getEmail(), user.getPassword(), user.getName(), user.getPhoneNumber());  
	}

	// returns all parents
	
	public static List<TOParent> getParents() { // we need to change the type of the toParents()

		List<TOParent> parentList = new ArrayList<>();
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Gets the app
		for (Parent user : coolSupplies.getParents()) {
			// email, password, name, phonenumber
			parentList.add(new TOParent(user.getEmail(), user.getPassword(), user.getName(), user.getPhoneNumber()));
		}
		return parentList;
	}
	
	//helper functions
	
	private static Parent findParentByEmail(String email) { //static?
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
		for (Parent user : coolSupplies.getParents()) {
            if (user.getEmail().equals(email)) {
                return user;
            }
        }
        return null;
	}

}
