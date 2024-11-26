package ca.mcgill.ecse.coolsupplies.controller;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.Parent;
import ca.mcgill.ecse.coolsupplies.model.Student;
import ca.mcgill.ecse.coolsupplies.model.Order;
import ca.mcgill.ecse.coolsupplies.model.BundleItem;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;

public class CoolSuppliesFeatureSet6Controller {

  public static String addStudentToParent(String studentName, String parentEmail) {
    Parent parent = (Parent) Parent.getWithEmail(parentEmail);

    if (parent == null) {
      return "The parent does not exist.";
    }

    Student student = Student.getWithName(studentName);

    if (student == null) {
      return "The student does not exist.";
    }

    try {
      parent.addStudent(student);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (Exception e) {
      return e.getMessage();
    }

    return "";
  }

  public static String deleteStudentFromParent(String studentName, String parentEmail) {
    Parent parent = (Parent) Parent.getWithEmail(parentEmail);

    if (parent == null) {
      return "The parent does not exist.";
    }

    try {
      // Find the student from the given name
      Student studentToDelete = Student.getWithName(studentName);

      if (studentToDelete == null) {
        return "The student does not exist.";
      }
      
      // Remove the specified student
      parent.removeStudent(studentToDelete);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (RuntimeException e) {
      return e.getMessage();
    }

    return "";
  }

  public static TOStudent getStudentOfParent(String studentName, String parentEmail) {
    Parent parent = (Parent) Parent.getWithEmail(parentEmail);

    if (parent == null) {
      return null;
    }

    List<Student> studentList = parent.getStudents();

    for (Student student : studentList) {
      String gradeLevel = student.getGrade().getLevel();

      if (student.getName().equals(studentName)) {
        return new TOStudent(studentName, gradeLevel);
      }
    }

    return null;
  }

  // returns all students of a parent
  public static List<TOStudent> getStudentsOfParent(String parentEmail) {
    Parent parent = (Parent) Parent.getWithEmail(parentEmail);
    List<TOStudent> TOStudentList = new ArrayList<>();
    if (parent == null) {
      return TOStudentList;
    }

    for (Student student : parent.getStudents()) {
      // Create TOStudent object corresponding to the student
      String name = student.getName();
      String gradeLevel = student.getGrade().getLevel();
      TOStudent TOStudentToAdd = new TOStudent(name, gradeLevel);

      // Add the TOStudent to the list
      TOStudentList.add(TOStudentToAdd);
    }

    return TOStudentList;
  }

  public static String startOrder(int number, Date date, String level, String parentEmail,
      String studentName) {
    Parent parent = (Parent) Parent.getWithEmail(parentEmail);
    if (parent == null) {
      return "The parent does not exist.";
    } 
    
    Student student = Student.getWithName(studentName);
    if (student == null) {
      return "The student does not exist.";
    }

    if (number <= 0) {
      return "The number must be greater than 0.";
    }

    try {
      BundleItem.PurchaseLevel purchaseLevel = BundleItem.PurchaseLevel.valueOf(level);
      Order order = parent.addOrder(number, date, purchaseLevel, student, CoolSuppliesApplication.getCoolSupplies());
      student.addOrder(order);

    } catch (IllegalArgumentException e) {
      return "The level must be Mandatory, Recommended, or Optional.";
    } catch (RuntimeException e) {
      return "The number must be unique.";
    }

    CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    return "";
  }

}


