package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.List;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Grade;
import ca.mcgill.ecse.coolsupplies.model.GradeBundle;
import ca.mcgill.ecse.coolsupplies.model.Student;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;

public class CoolSuppliesFeatureSet7Controller {

  public static String addGrade(String level) {

    //Checking that given grade level is not empty
    if (level == null || level.trim().isEmpty()) {
      return "The level must not be empty.";
    }

    try {

      //Checking if the grade level does not already exist
      Grade newGrade = findGradeByLevel(level);
      if (newGrade != null) {
        return "The level must be unique.";
      }

      //Creating new grade
      CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
      newGrade = new Grade(level, coolSupplies);
      coolSupplies.addGrade(newGrade);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());

    } catch (RuntimeException e) {
      return e.getMessage();
    }
    return "";
  }

  public static String updateGrade(String level, String newLevel) {

    //Checking that given grade level is not empty
    if (newLevel == null || newLevel.trim().isEmpty()) {
      return "The level must not be empty.";
    }

    try {
      //Checking if the grade level does not exist
      Grade grade = findGradeByLevel(level);
      if (grade == null) {
        return "The grade does not exist.";
      }

      //Checking if the new grade level does not already exist
      Grade newGrade = findGradeByLevel(newLevel);
      if (newGrade != null) {
        return "The level must be unique.";
      }

      grade.setLevel(newLevel);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (RuntimeException e) {
      return e.getMessage();
    }
		CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    return "";
  }

  public static String deleteGrade(String level) {

    //Checking if the grade level does not exist
    Grade grade = findGradeByLevel(level);
    if (grade == null) {
      return "The grade does not exist.";
    }

    try {

      // Unlinking the grade front other classes (Bundle and students)
      GradeBundle bundle = grade.getBundle();
      if (bundle != null) {
        bundle.setGrade(null);

      }
      List<Student> students = grade.getStudents();
      for (Student student : students) {
        student.setGrade(null);
      }

      CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies(); // Retrieve app
      coolSupplies.removeGrade(grade);
      grade.delete();
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());

    } catch (RuntimeException e) {
      return e.getMessage();
    }

    return "";
  }


  public static TOGrade getGrade(String level) {

    Grade grade = findGradeByLevel(level);
    if (grade == null) {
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

  // Find a grade using the level of the grade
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

