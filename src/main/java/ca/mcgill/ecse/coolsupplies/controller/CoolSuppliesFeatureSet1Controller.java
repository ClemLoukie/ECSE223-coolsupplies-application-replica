package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.List;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Order;
import ca.mcgill.ecse.coolsupplies.model.Parent;
import ca.mcgill.ecse.coolsupplies.model.Student;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;

/**
 * Controller for handling feature set 1 operations related to the CoolSupplies
 * system. Specifically, this class implements the following features: adding,
 * updating, and deleting parents, updating admin passwords, and retrieving a
 * list of all parents in the system.
 * 
 * @author Clementine Ruiz
 */
public class CoolSuppliesFeatureSet1Controller {

	/**
	 * This method updates the admin password in the CoolSupplies system.
	 * 
	 * @param password The new password to be set for the admin. It must be at least
	 *                 4 characters long and contain (!, #, or $), an upper case
	 *                 letter and lower case letter.
	 * @return A string message indicating the success or failure of the operation.
	 *         Returns an empty string if the password is updated successfully.
	 *         Returns a string indicating which parameter constraint was not
	 *         respected if not.
	 */
	public static String updateAdmin(String password) {

		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Retrieve app

		// Check if password length is not >=4
		if (password.length() < 4) {
			return "Password must be at least four characters long.";
		}

		// Check if password length respects criteria
		if (!correctPassword(password)) {
			return "Password must contain a special character out of !#$, an upper case character, and a lower case character.";
		}

		// Set updated password
		try {
			coolSupplies.getAdmin().setPassword(password);
			CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
		} catch (RuntimeException e) {
			return e.getMessage();
		}
		return "";
	}

	/**
	 * This method adds a new parent to the CoolSupplies system.
	 * 
	 * @param email       The email of the new parent. It must be unique and not
	 *                    equal to "admin@cool.ca".
	 * @param password    The password of the new parent. It must not be empty.
	 * @param name        The name of the new parent. It must not be empty.
	 * @param phoneNumber The phone number of the new parent. It must be exactly 7
	 *                    digits long.
	 * @return A string message indicating success or failure of the operation.
	 *         Returns an empty string if the parent is added successfully. Returns
	 *         a string indicating which parameter constraint was not respected if
	 *         not.
	 */
	public static String addParent(String email, String password, String name, int phoneNumber) {
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Retrieve app

		// Check if email is the admin email
		if (email.equals("admin@cool.ca")) {
			return "The email must not be admin@cool.ca.";
		}

		// Check if email exists
		Parent user = findParentByEmail(email);
		if (user != null) {
			return "The email must be unique.";
		}

		// Check if there is an empty argument for password
		if (password == null || password.trim().isEmpty()) {
			return "The password must not be empty.";
		}

		// Check if there is an empty argument for email
		if (email == null || email.trim().isEmpty()) {
			return "The email must not be empty.";
		}

		// Check if there is an empty argument for name
		if (name == null || name.trim().isEmpty()) {
			return "The name must not be empty.";
		}

		// Check if phone number does not have exactly 7 digits if it is specified
		if (phoneNumber != 0 && String.valueOf(phoneNumber).length() != 7) {
			return "The phone number must be seven digits.";
		}

		// Check if email contains spaces
		if (email.indexOf(' ') != -1) {
			return "The email must not contain spaces.";
		}

		// Check if email is properly formated
		if (!email.contains("@gmail.com") || email.length() == 10) {
			return "The email must be well-formed.";
		}

		// Add parent to coolsupplies list of parents
		try {
			Parent newParent = new Parent(email, password, name, phoneNumber, coolSupplies);
			coolSupplies.addParent(newParent);
			CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
		} catch (RuntimeException e) {
			return e.getMessage();
		}
		return "";
	}

	/**
	 * This method updates the details of an existing parent in the CoolSupplies
	 * system.
	 * 
	 * @param email          The email of the parent to be updated. It must not be
	 *                       empty and must refer to an existing parents email in
	 *                       the system.
	 * @param newPassword    The new password for the parent. It must not be empty.
	 * @param newName        The new name for the parent. It must not be empty.
	 * @param newPhoneNumber The new phone number for the parent. It must be 7
	 *                       digits.
	 * @return A message indicating the success or failure of the update. Returns an
	 *         empty string if the details of the parent are updated successfully.
	 *         Returns a string indicating which parameter constraint was not
	 *         respected if not.
	 */
	public static String updateParent(String email, String newPassword, String newName, int newPhoneNumber) {

		Parent parentUser = findParentByEmail(email);
		// Check if parent does not exist with said email
		if (parentUser == null) {
			return "The parent does not exist.";
		}

		// Check if there is an empty argument for name
		if (newName == null || newName.trim().isEmpty()) {
			return "The name must not be empty.";
		}

		// Check if there is an empty argument for password
		if (newPassword == null || newPassword.trim().isEmpty()) {
			return "The password must not be empty.";
		}

		// Check if phone number does not have exactly 7 digits
		if (String.valueOf(newPhoneNumber).length() != 7) {
			return "The phone number must be seven digits.";
		}

		// Update parents attributes
		try {
			parentUser.setPassword(newPassword);
			parentUser.setName(newName);
			parentUser.setPhoneNumber(newPhoneNumber);
			CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
		} catch (RuntimeException e) {
			return e.getMessage();
		}
		return "";
	}

	/**
	 * This method deletes a parent from the CoolSupplies system. If the parent has
	 * associated students, their parent is changed to Null (i.e. the relationship
	 * is removed).
	 * 
	 * @param email The email of the parent to be deleted.
	 * @return A message indicating success or failure of the deletion. Returns an
	 *         empty string if the parent was successfully deleted.
	 */
	public static String deleteParent(String email) {
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Retrieve system

		Parent parentUser = findParentByEmail(email);
		// Check if parent does not exist with said email
		if (parentUser == null) {
			return "The parent does not exist.";
		}
		
		try {
			parentUser.delete();
			CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
		} catch (RuntimeException e) {
			return e.getMessage();
		}

		return "";
	}

	/**
	 * This method retrieves a parent's details based on their email.
	 * 
	 * @param email The email of the parent to retrieve.
	 * @return A TOParent object containing the parent's details, or null if the
	 *         parent does not exist.
	 */
	public static TOParent getParent(String email) {

		// Check if parent does not exist with said email
		Parent parentUser = findParentByEmail(email);
		if (parentUser == null) {
			return null;
		}
		return new TOParent(parentUser.getEmail(), parentUser.getPassword(), parentUser.getName(),
				parentUser.getPhoneNumber());
	}

	/**
	 * This method retrieves a list of all parents in the CoolSupplies system.
	 * 
	 * @return A list of TOParent objects containing the details of all parents.
	 */
	public static List<TOParent> getParents() {

		List<TOParent> parentList = new ArrayList<>();
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Retrieve system
		for (Parent parentUser : coolSupplies.getParents()) {
			// add TOParent object to list with same email, password, name, phonenumber
			parentList.add(new TOParent(parentUser.getEmail(), parentUser.getPassword(), parentUser.getName(),
					parentUser.getPhoneNumber()));
		}
		return parentList;
	}

// -------------------------------- Helper Function ---------------------------

	/**
	 * This helper method finds a parent in the system by their email address.
	 * 
	 * @param email The email address of the parent to find.
	 * @return The Parent object if found, or null if not found.
	 */
	private static Parent findParentByEmail(String email) {
		CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
		for (Parent parentUser : coolSupplies.getParents()) { // For each parent in the coolsupplies system
			if (parentUser.getEmail().equals(email)) { // If parent is found
				return parentUser;
			}
		}
		return null;
	}

	/**
	 * This helper method verifies that a password contains one of (!, #, or $), at
	 * least one lowercase letter and at least one uppercase letter.
	 * 
	 * @param password The password to verify.
	 * @return True if the password meets the above criteria, false if not.
	 */
	private static boolean correctPassword(String password) {
		boolean lowerCase = false;
		boolean capital = false;
		boolean specialChar = false;

		for (int i = 0; i < password.length(); i++) { // For each character in password
			char elt = password.charAt(i);
			if (Character.isUpperCase(elt)) { // If character is upper case
				capital = true;
			} else if (Character.isLowerCase(elt)) { // If character is lower case
					lowerCase = true;
			} else if (elt == '!' || elt == '#' || elt == '$') { // If character is one of (!, #, or $)
	            specialChar = true;
	        }
		}
		return lowerCase && capital && specialChar;
	}
}
