package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.List;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Parent;

// How to return errors

public class CoolSuppliesFeatureSet1Controller {

	public static String updateAdmin(String password) {
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Retrieve app
		coolSupplies.getAdmin().setPassword(password);
		return "";
	}

	public static String addParent(String email, String password, String name, int phoneNumber) {
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Retrieve app

		// Email exists - only unique variable
		Parent user = findParentByEmail(email);
		if (user != null) {
			throw new IllegalArgumentException("Error: A Parent with the same email already exists");
		}

		// Empty arguments for email or password
		if (password == null || password.trim().isEmpty() || email == null || email.trim().isEmpty()) {
			throw new IllegalArgumentException("Error: Password and Email cannot be empty"); // do we need to seperate?
		}

		// Add parent to coolsupplies list of parents
		Parent newParent = new Parent(email, password, name, phoneNumber, coolSupplies);
		coolSupplies.addParent(newParent);
		return ""; // what do we return?
	}

	public static String updateParent(String email, String newPassword, String newName, int newPhoneNumber) {

		// Input check
		Parent parentUser = findParentByEmail(email);
		if (parentUser == null) { // Check if parent exists with said email
			throw new IllegalArgumentException("Error: Parent with the specified email does not exist.");
		}

		if (newPassword == null || newPassword.trim().isEmpty()) { // Check id password is existent
			throw new IllegalArgumentException("Error: Password cannot be empty");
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
			throw new IllegalArgumentException("Error: Parent with the specified email does not exist.");
		}
		coolSupplies.removeParent(parentUser);
		return "";
	}

	public static TOParent getParent(String email) {
		Parent parentUser = findParentByEmail(email);
		if (parentUser == null) {
			throw new IllegalArgumentException("Error: Parent with the specified email does not exist.");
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

}
