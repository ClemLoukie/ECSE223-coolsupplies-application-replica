package ca.mcgill.ecse.coolsupplies.features;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.controller.*;
import ca.mcgill.ecse.coolsupplies.model.*;
import ca.mcgill.ecse.coolsupplies.model.BundleItem.PurchaseLevel;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import jdk.jshell.Snippet.Status;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Map;
import java.text.ParseException;


public class OrderStepDefinitions {
	private CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();

	/**
	 * @author Maxime Courchesne
	 */
	@Given("the following parent entities exist in the system")
	public void the_following_parent_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
		List<Map<String, String>> parents = dataTable.asMaps(String.class, String.class);
		for (Map<String, String> parent : parents) {
			String name = parent.get("name");
			int phoneNumber = Integer.parseInt(parent.get("phoneNumber"));
			String email = parent.get("email");
			String password = parent.get("password");
			coolSupplies.addParent(email, password, name, phoneNumber);
		}
	}

	/**
	 * @author Maxime Courchesne
	 */
	@Given("the following grade entities exist in the system")
	public void the_following_grade_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
		List<Map<String, String>> grades = dataTable.asMaps(String.class, String.class);
		for (Map<String, String> grade : grades) {
			String level = grade.get("level");
			coolSupplies.addGrade(level);
		}
	}

	/**
	 * @author Maxime Courchesne
	 */
	@Given("the following student entities exist in the system")
	public void the_following_student_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
		List<Map<String, String>> students = dataTable.asMaps(String.class, String.class);
		for (Map<String, String> student : students) {
			String name = student.get("name");
			String gradeLevel = student.get("gradeLevel");
			Grade grade = Grade.getWithLevel(gradeLevel);
			coolSupplies.addStudent(name, grade);
		}
	}

	/**
	 * @author Maxime Courchesne
	 */
	@Given("the following student entities exist for a parent in the system")
	public void the_following_student_entities_exist_for_a_parent_in_the_system(
			io.cucumber.datatable.DataTable dataTable) {
		List<Map<String, String>> students = dataTable.asMaps(String.class, String.class);
		for (Map<String, String> student : students) {
			String name = student.get("name");
			String parentEmail = student.get("parentEmail");
			CoolSuppliesFeatureSet6Controller.addStudentToParent(name, parentEmail);
		}
	}

	/**
	 * @author Maxime Courchesne
	 */
	@Given("the following item entities exist in the system")
	public void the_following_item_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
		List<Map<String, String>> items = dataTable.asMaps(String.class, String.class);
		for (Map<String, String> item : items) {
			String name = item.get("name");
			int price = Integer.parseInt(item.get("price"));
			CoolSuppliesFeatureSet3Controller.addItem(name, price);
		}
	}

	/**
	 * @author Maxime Courchesne
	 */
	@Given("the following grade bundle entities exist in the system")
	public void the_following_grade_bundle_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
		List<Map<String, String>> gradesBundles = dataTable.asMaps(String.class, String.class);
		for (Map<String, String> gradesBundle : gradesBundles) {
			String name = gradesBundle.get("name");
			String gradeLevel = gradesBundle.get("gradeLevel");
			int discount = Integer.parseInt(gradesBundle.get("discount"));
			CoolSuppliesFeatureSet4Controller.addBundle(name, discount, gradeLevel);
		}
	}

	/**
	 * @author Maxime Courchesne
	 */
	@Given("the following bundle item entities exist in the system")
	public void the_following_bundle_item_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {
		List<Map<String, String>> bundlesItems = dataTable.asMaps(String.class, String.class);
		for (Map<String, String> bundlesItem : bundlesItems) {
			int quantity = Integer.parseInt(bundlesItem.get("quantity"));
			String gradeBundleName = bundlesItem.get("gradeBundleName");
			String itemName = bundlesItem.get("itemName");
			String level = bundlesItem.get("level");
			CoolSuppliesFeatureSet5Controller.addBundleItem(quantity, level, itemName, gradeBundleName);
		}
	}

	/**
	 * @author Clementine Ruiz
	 */
	@Given("the following order entities exist in the system")
	public void the_following_order_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {

		List<Map<String, String>> orders = dataTable.asMaps(String.class, String.class);

		for (Map<String, String> order : orders) {

			int number = Integer.parseInt(order.get("number"));
			Date date = Date.valueOf(order.get("date"));
			BundleItem.PurchaseLevel level = getLevelFromString(order.get("level"));
			Parent parent = findParentByName(order.get("parentEmail"));
			Student student = findStudentByName( order.get("studentName"));
					
			String status = order.get("status");  // returns null if not there
			String authorizationCode = order.get("authorizationCode"); // returns null if not there
			String penaltyAuthorizationCode = order.get("penaltyAuthorizationCode"); // returns null if not there

			
			Order new_order = CoolSuppliesApplication.getCoolSupplies().addOrder(number, date, level, parent, student);

			new_order.setAuthorizationCode(authorizationCode); // sets to null if non existent
			new_order.setPenaltyAuthorizationCode(penaltyAuthorizationCode); // sets to null if non existent
			
			if (status != null) {
				setOrderStatus(new_order, status);
			}

		}
	}

	/**
	 * @author Clementine Ruiz
	 */
	@Given("the following order item entities exist in the system")
	public void the_following_order_item_entities_exist_in_the_system(io.cucumber.datatable.DataTable dataTable) {

		List<Map<String, String>> orderItems = dataTable.asMaps(String.class, String.class);

		for (Map<String, String> orderItem : orderItems) {
			int quantity = Integer.parseInt(orderItem.get("quantity"));
			int orderNumber = Integer.parseInt(orderItem.get("orderNumber"));
			String itemName = orderItem.get("itemName");
			CoolSuppliesFeatureOrderController.addItemToOrder(orderNumber, itemName, quantity);
		}
	}

	/**
	 * @author Clementine Ruiz
	 */
	@Given("the order {string} is marked as {string}")
	public void the_order_is_marked_as(String string, String string2) {
		Order pointed_order = CoolSuppliesApplication.getCoolSupplies().getOrder(Integer.parseInt(string));
		setOrderStatus(pointed_order, string2);
	}

	@When("the parent attempts to update an order with number {string} to purchase level {string} and student with name {string}")
	public void the_parent_attempts_to_update_an_order_with_number_to_purchase_level_and_student_with_name(
			String string, String string2, String string3) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("the parent attempts to add an item {string} with quantity {string} to the order {string}")
	public void the_parent_attempts_to_add_an_item_with_quantity_to_the_order(String string, String string2,
			String string3) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("the parent attempts to update an item {string} with quantity {string} in the order {string}")
	public void the_parent_attempts_to_update_an_item_with_quantity_in_the_order(String string, String string2,
			String string3) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("the parent attempts to delete an item {string} from the order {string}")
	public void the_parent_attempts_to_delete_an_item_from_the_order(String string, String string2) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("the parent attempts to get from the system the order with number {string}")
	public void the_parent_attempts_to_get_from_the_system_the_order_with_number(String string) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("the parent attempts to cancel the order {string}")
	public void the_parent_attempts_to_cancel_the_order(String string) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("the parent attempts to pay for the order {string} with authorization code {string}")
	public void the_parent_attempts_to_pay_for_the_order_with_authorization_code(String string, String string2) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("the admin attempts to start a school year for the order {string}")
	public void the_admin_attempts_to_start_a_school_year_for_the_order(String string) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("the parent attempts to pay penalty for the order {string} with penalty authorization code {string} and authorization code {string}")
	public void the_parent_attempts_to_pay_penalty_for_the_order_with_penalty_authorization_code_and_authorization_code(
			String string, String string2, String string3) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("the student attempts to pickup the order {string}")
	public void the_student_attempts_to_pickup_the_order(String string) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@When("the school admin attempts to get from the system all orders")
	public void the_school_admin_attempts_to_get_from_the_system_all_orders() {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the order {string} shall contain penalty authorization code {string}")
	public void the_order_shall_contain_penalty_authorization_code(String string, String string2) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the order {string} shall not contain penalty authorization code {string}")
	public void the_order_shall_not_contain_penalty_authorization_code(String string, String string2) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the order {string} shall not contain authorization code {string}")
	public void the_order_shall_not_contain_authorization_code(String string, String string2) {
		// Write code here that turns the phrase above into concrete actions
		// throw new io.cucumbser.java.PendingException();
	}

	@Then("the order {string} shall not exist in the system")
	public void the_order_shall_not_exist_in_the_system(String string) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the order {string} shall contain authorization code {string}")
	public void the_order_shall_contain_authorization_code(String string, String string2) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the order {string} shall contain {string} item")
	public void the_order_shall_contain_item(String string, String string2) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the order {string} shall not contain {string}")
	public void the_order_shall_not_contain(String string, String string2) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the number of order items in the system shall be {string}")
	public void the_number_of_order_items_in_the_system_shall_be(String string) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the order {string} shall contain {string} items")
	public void the_order_shall_contain_items(String string, String string2) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the order {string} shall not contain {string} with quantity {string}")
	public void the_order_shall_not_contain_with_quantity(String string, String string2, String string3) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the order {string} shall contain {string} with quantity {string}")
	public void the_order_shall_contain_with_quantity(String string, String string2, String string3) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the order {string} shall be marked as {string}")
	public void the_order_shall_be_marked_as(String string, String string2) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the number of orders in the system shall be {string}")
	public void the_number_of_orders_in_the_system_shall_be(String string) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the order {string} shall contain level {string} and student {string}")
	public void the_order_shall_contain_level_and_student(String string, String string2, String string3) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the error {string} shall be raised")
	public void the_error_shall_be_raised(String string) {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

	@Then("the following order entities shall be presented")
	public void the_following_order_entities_shall_be_presented(io.cucumber.datatable.DataTable dataTable) {
		// Write code here that turns the phrase above into concrete actions
		// For automatic transformation, change DataTable to one of
		// E, List[E], List[List[E]], List[Map[K,V]], Map[K,V] or
		// Map[K, List[V]]. E,K,V must be a String, Integer, Float,
		// Double, Byte, Short, Long, BigInteger or BigDecimal.
		//
		// For other transformations you can register a DataTableType.
		throw new io.cucumber.java.PendingException();
	}

	@Then("the following order items shall be presented for the order with number {string}")
	public void the_following_order_items_shall_be_presented_for_the_order_with_number(String string,
			io.cucumber.datatable.DataTable dataTable) {
		// Write code here that turns the phrase above into concrete actions
		// For automatic transformation, change DataTable to one of
		// E, List[E], List[List[E]], List[Map[K,V]], Map[K,V] or
		// Map[K, List[V]]. E,K,V must be a String, Integer, Float,
		// Double, Byte, Short, Long, BigInteger or BigDecimal.
		//
		// For other transformations you can register a DataTableType.
		throw new io.cucumber.java.PendingException();
	}

	@Then("no order entities shall be presented")
	public void no_order_entities_shall_be_presented() {
		// Write code here that turns the phrase above into concrete actions
		throw new io.cucumber.java.PendingException();
	}

}

// -------- helper Functions ---------

private void setOrderStatus(Order o, String status) {
	
	// We assume the initial status is Started
	if (status.equals("Started")) {
		return;
	}
	if (status.equals("Penalized")) {
		o.startSchoolYear(); // penalizes as nothing has been paid

	} else {
		o.payForOrder(); // sets status to paid
		if (!status.equals("Paid")) {
			o.startSchoolYear(); // sets status to prepared
			if (status.equals("PickedUp")) {
				o.pickupOrder(); // sets status to pickedup
			}
		}
	}
	
}

private static Student findStudentByName(String name) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (Student student : coolSupplies.getStudents()) {
        if (student.getName().equals(name)) {
            return student;
        }
    }
    return null;
}

private static Parent findParentByName(String name) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (Parent parent : coolSupplies.getParents()) {
        if (parent.getName().equals(name)) {
            return parent;
        }
    }
    return null;
}

private static BundleItem.PurchaseLevel getLevelFromString(String level) {
	if (level.equals("Mandatory")) {
		return BundleItem.PurchaseLevel.Mandatory;
	} else if (level.equals("Recommended")) {
		return BundleItem.PurchaseLevel.Recommended;
	} else {
		return BundleItem.PurchaseLevel.Optional;
	}
}
	
}
