package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.List;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Parent;

public class CoolSuppliesFeatureSet1Controller {

	public static String updateAdmin(String password) {
		
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Retrieve app
		
		if (password.length()<4){
			return "Password must be at least four characters long.";
		}
		
		if (!correctPassword(password)) {
			return "Password must contain a special character out of !#$, an upper case character, and a lower case character";
		}

		
		coolSupplies.getAdmin().setPassword(password);
		return "";
	}

	public static String addParent(String email, String password, String name, int phoneNumber) {
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Retrieve app

		// Email exists - only unique variable
		Parent user = findParentByEmail(email);
		if (user != null) {
			return "The email must be unique.";
		}

		// Empty arguments for email or password
		if (password == null || password.trim().isEmpty()) {
			return "The password must not be empty.";
		}
		
		if (email == null || email.trim().isEmpty()) {
			return "The email must not be empty."; 
		}
		
		if (name == null || name.trim().isEmpty()) {
			return "The name must not be empty."; 
		}
		
		if (String.valueOf(phoneNumber).length() != 7) {
			return "The phone number must be seven digits."; 
		}
		
		if (email.equals("admin@cool.ca")) {
			return "The email must not be admin@cool.ca"; 
		}
				
		if (email.indexOf(' ') != -1) {
			return "The email must not contain spaces."; 
		}
		
		if (!email.contains("@gmail.com") || email.length() == 10) {
			return "The email must be well-formed."; 
		}

		// Add parent to coolsupplies list of parents
		Parent newParent = new Parent(email, password, name, phoneNumber, coolSupplies);
		coolSupplies.addParent(newParent);
		return "";
	}

	public static String updateParent(String email, String newPassword, String newName, int newPhoneNumber) {

		// Input check
		Parent parentUser = findParentByEmail(email);
		if (parentUser == null) { // Check if parent exists with said email
			return "The parent does not exist.";
		}
		
		if (newName == null || newName.trim().isEmpty()) {
			return "The name must not be empty."; 
		}

		if (newPassword == null || newPassword.trim().isEmpty()) { // Check id password is existent
			return "The password must not be empty.";
		}
		
		if (String.valueOf(newPhoneNumber).length() != 7) {
			return "The phone number must be seven digits."; 
		}

		parentUser.setPassword(newPassword);
		parentUser.setName(newName);
		parentUser.setPhoneNumber(newPhoneNumber);
		return "";
	}

	public static String deleteParent(String email) {
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Retrieve app

		// Input check
		Parent parentUser = findParentByEmail(email);
		if (parentUser == null) { // for every method check if argument maps to existing variable
			return "The parent does not exist.";
		}
		coolSupplies.removeParent(parentUser);
		return "";
	}

	public static TOParent getParent(String email) {
		Parent parentUser = findParentByEmail(email);
		if (parentUser == null) {
			//throw new IllegalArgumentException("Error: Parent with the specified email does not exist."); //?
			return null;
		}
		return new TOParent(parentUser.getEmail(), parentUser.getPassword(), parentUser.getName(),
				parentUser.getPhoneNumber());
	}

	// returns all parents
	public static List<TOParent> getParents() { // we need to change the type of the toParents()

		List<TOParent> parentList = new ArrayList<>();
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Gets the app
		for (Parent parentUser : coolSupplies.getParents()) {
			// email, password, name, phonenumber
			parentList.add(new TOParent(parentUser.getEmail(), parentUser.getPassword(), parentUser.getName(),
					parentUser.getPhoneNumber()));
		}
		return parentList;
	}

// -------------------------------- Helper Function ---------------------------

	private static Parent findParentByEmail(String email) { // static?
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
		for (Parent parentUser : coolSupplies.getParents()) {
			if (parentUser.getEmail().equals(email)) {
				return parentUser;
			}
		}
		return null;
	}
	
	private static boolean correctPassword(String password) {
		boolean lowerCase = false;
		boolean capital = false;
		
		for (int i = 0; i < password.length(); i++) {
			char elt = password.charAt(i);
            if (Character.isUpperCase(elt)) {
            	capital = true; // Exit the loop once a lower case letter is found
            }else {
            	if (Character.isLowerCase(elt)) {
            		lowerCase = true;
            	}
            }
		}
		return lowerCase && capital && password.contains("!") && password.contains("#") && password.contains("$");
		}
}
