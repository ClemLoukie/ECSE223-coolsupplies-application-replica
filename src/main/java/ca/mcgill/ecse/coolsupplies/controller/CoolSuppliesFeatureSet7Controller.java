package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.List;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Grade;
import ca.mcgill.ecse.coolsupplies.model.GradeBundle;
import ca.mcgill.ecse.coolsupplies.model.Student;

public class CoolSuppliesFeatureSet7Controller {

  public static String addGrade(String level) {
	    
	    if (level == null || level.trim().isEmpty()) {
	        //throw new IllegalArgumentException("Error: Grade level cannot be empty");
	        return "Error: Grade level cannot be empty";
	    }

	    try {
	        CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
	        for (Grade existingGrade : coolSupplies.getGrades()) {
	            if (existingGrade.getLevel().equals(level)) {
	                //throw new IllegalArgumentException("Error: A grade with the same level already exists");
	                return "Error: A grade with the same level already exists";
	            }
	        }

	        Grade newGrade = new Grade(level, coolSupplies);
	        coolSupplies.addGrade(newGrade);
	    } catch (RuntimeException e) {
	        return e.getMessage();
	    }
	    return "";
  }

  public static String updateGrade(String level, String newLevel) {
	    if (newLevel == null || newLevel.trim().isEmpty()) {
	        // throw new IllegalArgumentException("Error: New grade level cannot be empty");
	        return "Error: New grade level cannot be empty";
	    }
	    
	    try {
	        Grade grade = findGradeByLevel(level);
	        if (grade == null) {
	            // throw new IllegalArgumentException("Error: Grade with the specified level does not exist");
	            return "Error: Grade with the specified level does not exist";
	        }

	        grade.setLevel(newLevel);
	    } catch (RuntimeException e) {
	        return e.getMessage();
	    }
	    return "";
  }

  public static String deleteGrade(String level) {
	  Grade grade = findGradeByLevel(level);
	    if (grade == null) {
	        // throw new IllegalArgumentException("Error: Grade with the specified level does not exist.");
	        return "The grade does not exist.";
	    }

	    try {
	    GradeBundle bundle = grade.getBundle();
	    if (bundle != null) {
	        bundle.setGrade(null);
	        
	    	}	
	    List <Student> students = grade.getStudents();
	    for (Student student: students) {
	    	student.setGrade(null);
	    	}
	    
	    grade.delete();

	    } catch (RuntimeException e) {
	        return e.getMessage();
	    }
	    return "";
}

  

  public static TOGrade getGrade(String level) {
	  Grade grade = findGradeByLevel(level);
	    if (grade == null) {
	        //throw new IllegalArgumentException("Error: Grade with the specified level does not exist.");
	        return null;
	    }
	    return new TOGrade(grade.getLevel());
  }

  // returns all grades
  public static List<TOGrade> getGrades() {
	  
	  List<TOGrade> gradeList = new ArrayList<>();
	  CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
	  for (Grade grade : coolSupplies.getGrades()) {
	      gradeList.add(new TOGrade(grade.getLevel()));
	  }
	  return gradeList;
  }



//____________________________________Helper Functions____________________________________

private static Grade findGradeByLevel(String gradeLevel) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (Grade grade : coolSupplies.getGrades()) {
        if (grade.getLevel().equals(gradeLevel)) {
            return grade;
        }
    }
    return null;
}

}

