package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.List;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Grade;
import ca.mcgill.ecse.coolsupplies.model.Parent;

import ca.mcgill.ecse.coolsupplies.model.Student;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;

public class CoolSuppliesFeatureSet2Controller {

  public static String addStudent(String name, String gradeLevel) {
    if (name == null || name.trim().isEmpty()) {
      return "The name must not be empty.";
    }
    if (gradeLevel == null || gradeLevel.trim().isEmpty()) {
      return "The grade does not exist.";
    }

    try {
      CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
      for (Student existingStudent : coolSupplies.getStudents()) {
        if (existingStudent.getName().equals(name)) {
          return "The name must be unique.";
        }
      }
      Grade grade = findGradeByLevel(gradeLevel);
      if (grade == null) {
        return "The grade does not exist.";
      }


      Student newStudent = new Student(name, coolSupplies, grade);
      coolSupplies.addStudent(newStudent);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (RuntimeException e) {
      return e.getMessage();
    }
    return "";
  }

  public static String updateStudent(String name, String newName, String newGradeLevel) {
    if (newName == null || newName.trim().isEmpty()) {
      return "The name must not be empty.";
    }
    if (newGradeLevel == null || newGradeLevel.trim().isEmpty()) {
      return "The grade must not be empty";
    }

    try {
      CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
      Student student = findStudentByName(name);
      if (student == null) {
        return "The student does not exist.";
      }
      Grade grade = findGradeByLevel(newGradeLevel);
      if (grade == null) {
        return "The grade does not exist.";
      }

      Student newStudent = findStudentByName(newName);
      if (newStudent != null) {
        return "The name must be unique.";
      }

      student.setName(newName);
      student.setGrade(grade);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (RuntimeException e) {
      return e.getMessage();
    }

    return "";
  }

  public static String deleteStudent(String name) {
    Student student = findStudentByName(name);
    if (student == null) {
      return "The student does not exist.";
    }

    try {
      student.delete();
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (RuntimeException e) {
      return e.getMessage();
    }

    return "";
  }

  public static TOStudent getStudent(String name) {
    Student student = findStudentByName(name);
    if (student == null) {
      return null;
    }

    return new TOStudent(student.getName(), student.getGrade().getLevel());
  }

  public static List<TOStudent> getStudents() {
    List<TOStudent> studentList = new ArrayList<>();
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (Student student : coolSupplies.getStudents()) {
      studentList.add(new TOStudent(student.getName(), student.getGrade().getLevel()));
    }
    return studentList;
  }

  public static String getParentName(String name){
    Parent parent = findStudentByName(name).getParent();
    if (parent == null)
      return null;

    return parent.getEmail();
  }

  public static List<TOStudent> getStudentsInGrade(String gradeName) {
    Grade grade = findGradeByLevel(gradeName);
    List<TOStudent> studentsInGrade = new ArrayList<>();
    for (Student s : grade.getStudents()) {
      studentsInGrade.add(new TOStudent(s.getName(), s.getGrade().getLevel()));
    }
    return studentsInGrade;
  }

  // ____________________________________Helper Function____________________________________

  private static Student findStudentByName(String name) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (Student student : coolSupplies.getStudents()) {
      if (student.getName().equals(name)) {
        return student;
      }
    }
    return null;
  }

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
