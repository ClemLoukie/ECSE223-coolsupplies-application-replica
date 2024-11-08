package ca.mcgill.ecse.coolsupplies.application;

import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Grade;
import ca.mcgill.ecse.coolsupplies.model.Parent;
import ca.mcgill.ecse.coolsupplies.model.Student;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;
import java.io.FileNotFoundException;

public class CoolSuppliesApplication {

  private static CoolSupplies coolSupplies;

  public static void main(String[] args) {
    testPersistence();
  }

  public static CoolSupplies getCoolSupplies() {
    if (coolSupplies == null) {
      coolSupplies = CoolSuppliesPersistence.load();
    }
    return coolSupplies;
  }
  public static void testPersistence() {
    CoolSupplies coolSupplies = getCoolSupplies();
    Grade grade = coolSupplies.addGrade("Grade 3");
    int num = 1989;
    Parent parent = coolSupplies.addParent("boyolouis@gmailcom", "123455pass", "IanIsLookingAtThisRightNow", num);
    Student student = coolSupplies.addStudent("LoganTheWizardProgrammer", grade);
    parent.addStudent(student);
    CoolSuppliesPersistence.save();

  }


}