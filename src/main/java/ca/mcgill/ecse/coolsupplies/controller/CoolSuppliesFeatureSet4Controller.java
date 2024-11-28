package ca.mcgill.ecse.coolsupplies.controller;

import java.util.List;
import java.util.ArrayList;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Grade;
import ca.mcgill.ecse.coolsupplies.model.GradeBundle;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;

public class CoolSuppliesFeatureSet4Controller {

  public static String addBundle(String name, int discount, String gradeLevel) {

    if (name == null || name.trim().isEmpty()) {
      // throw new IllegalArgumentException("Error: Bundle name cannot be empty");
      return "The name must not be empty.";
    }
    if (discount < 0) {
      // throw new IllegalArgumentException("Error: Discount cannot be negative");
      return "The discount must be greater than or equal to 0 and less than or equal to 100.";
    }
    if (discount >= 100) {
      return "The discount must be greater than or equal to 0 and less than or equal to 100.";
    }
    if (gradeLevel == null || gradeLevel.trim().isEmpty()) {
      // throw new IllegalArgumentException("Error: Grade level cannot be empty");
      return "Error: Grade level cannot be empty";
    }

    try {
      CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
      for (GradeBundle existingBundle : coolSupplies.getBundles()) {
        if (existingBundle.getName().equals(name)) {
          // throw new IllegalArgumentException("Error: A bundle with the same name
          // already exists");
          return "The name must be unique.";
        }
      }

      Grade grade = findGradeByLevel(gradeLevel);

      if (grade == null) {
        // throw new IllegalArgumentException("Error: Grade with the specified level
        // does not exist");
        return "The grade does not exist.";
      }
      if (grade.getBundle() != null) {
        return "A bundle already exists for the grade.";
      }
      GradeBundle newBundle = new GradeBundle(name, discount, coolSupplies, grade);
      grade.setBundle(newBundle);
      coolSupplies.addBundle(newBundle);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (RuntimeException e) {
      return e.getMessage();
    }

    return "";
  }

  public static String updateBundle(String name, String newName, int newDiscount, String newGradeLevel) {

    if (newName == null || newName.trim().isEmpty()) {
      // throw new IllegalArgumentException("Error: New bundle name cannot be empty");
      return "The name must not be empty.";
    }
    if (newDiscount < 0) {
      // throw new IllegalArgumentException("Error: Discount cannot be negative");
      return "The discount must be greater than or equal to 0 and less than or equal to 100.";
    }
    if (newDiscount >= 100) {
      return "The discount must be greater than or equal to 0 and less than or equal to 100.";
    }
    if (newGradeLevel == null || newGradeLevel.trim().isEmpty()) {
      // throw new IllegalArgumentException("Error: New grade level cannot be empty");
      return "Error: New grade level cannot be empty";
    }

    try {

      GradeBundle bundle = findBundleByName(name);
      if (bundle == null) {
        return "The bundle does not exist.";
      }

      GradeBundle existingBundleWithNewName = findBundleByName(newName);
      if (existingBundleWithNewName != null && !existingBundleWithNewName.equals(bundle)) {
          return "The name must be unique.";
      }
      
      Grade newGrade = findGradeByLevel(newGradeLevel);
      if (newGrade == null) {
        return "The grade does not exist.";
      }

      if (newGrade.getBundle() != null && !newGrade.getBundle().equals(bundle)) {
        return "A bundle already exists for the grade.";
      }

      bundle.setName(newName);
      bundle.setDiscount(newDiscount);
      newGrade.setBundle(bundle);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (RuntimeException e) {
      return e.getMessage();
    }

    return "";
  }

  public static String deleteBundle(String name) {
    GradeBundle bundle = findBundleByName(name);
    if (bundle == null) {
      // throw new IllegalArgumentException("Error: Bundle with the specified name
      // does not exist.");
      return "The grade bundle does not exist.";
    }

    try {
      Grade grade = bundle.getGrade();
      if (grade != null) {
        grade.setBundle(null);
        bundle.delete();
      }

      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (RuntimeException e) {
      return e.getMessage();
    }

    return "";
  }

  public static TOGradeBundle getBundle(String name) {

    GradeBundle bundle = findBundleByName(name);
    if (bundle == null) {
      // throw new IllegalArgumentException("Error: Bundle with the specified name
      // does not exist.");
      return null;
    }
    return new TOGradeBundle(bundle.getName(), bundle.getDiscount(), bundle.getGrade().getLevel());
  }

  public static List<TOGradeBundle> getBundles() {

    List<TOGradeBundle> bundleList = new ArrayList<>();
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (GradeBundle bundle : coolSupplies.getBundles()) {
      bundleList.add(new TOGradeBundle(bundle.getName(), bundle.getDiscount(), bundle.getGrade().getLevel()));
    }
    return bundleList;
  }

  public static int getNumberItemsInBundle(String name){
    GradeBundle bundle = findBundleByName(name);
    if (bundle == null) {
      return 0;
    }

    return bundle.getBundleItems().size();
  }

// ____________________________________Helper Functions____________________________________

  private static Grade findGradeByLevel(String gradeLevel) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (Grade grade : coolSupplies.getGrades()) {
      if (grade.getLevel().equals(gradeLevel)) {
        return grade;
      }
    }
    return null;
  }

  private static GradeBundle findBundleByName(String name) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (GradeBundle bundle : coolSupplies.getBundles()) {
      if (bundle.getName().equals(name)) {
        return bundle;
      }
    }
    return null;
  }
}
