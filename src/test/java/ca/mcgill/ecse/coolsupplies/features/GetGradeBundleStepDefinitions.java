package ca.mcgill.ecse.coolsupplies.features;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import ca.mcgill.ecse.coolsupplies.controller.TOGradeBundle;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.GradeBundle;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.controller.CoolSuppliesFeatureSet4Controller;

import java.util.List;
import java.util.Map;

public class GetGradeBundleStepDefinitions {
  private String error;
  private boolean equals;
  
  
  /**
   * @author Remy Laurendeau
   */
  @When("the school admin attempts to get from the system all the bundles \\(p9)")
  public void the_school_admin_attempts_to_get_from_the_system_all_the_bundles_p9() {
    try {
    	CoolSuppliesFeatureSet4Controller.getBundles();
    } catch(IllegalArgumentException e) {
    	error = "Error: No Bundles exist";
    }
	  
  }

  /**
   * @author Clara Stirling
   */
  @When("the school admin attempts to get from the system the grade bundle with name {string} \\(p9)")
  public void the_school_admin_attempts_to_get_from_the_system_the_grade_bundle_with_name_p9(
      String name) {
	  try {
	    	CoolSuppliesFeatureSet4Controller.getBundle(name);
	    } catch(IllegalArgumentException e) {
	    	error = "Error: Bundle with the specified name does not exist.";
	    }
  }

  /**
   * @author Ian Moore
   */
  @Then("the following grade bundle entities shall be presented \\(p9)")
  public void the_following_grade_bundle_entities_shall_be_presented_p9(
      io.cucumber.datatable.DataTable dataTable) {
	  List<Map<String, String>> rows = dataTable.asMaps();
	  
	  for (var row : rows) {
		  
		  String level = row.get("gradeLevel");
	      String name = row.get("name");
	      int discount = Integer.parseInt(row.get("discount"));
	      equals = false;
	      
	      CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
	        for (GradeBundle bundle : coolSupplies.getBundles()) {
	            equals = bundle.getName().equals(name) & bundle.getGrade().getLevel().equals(level) & ( bundle.getDiscount() == discount );
	            if (equals) {
	            	break;
	            }
	        }
	      
	  assertTrue(equals, "One or more grades where not present");
	      
	  }
	  
  
  }
  
  
  /**
   * @author Remy Laurendeau
   */
  @Then("no grade bundle entities shall be presented \\(p9)")
  public void no_grade_bundle_entities_shall_be_presented_p9() {
    
    assertTrue(error.equals("Error: Bundle with the specified name does not exist."), "At least one grade bundle entity is present");
    
  }
  
  


private void callController(String result) {
    if (!result.isEmpty()) {
      error += result;
    }
  }
}