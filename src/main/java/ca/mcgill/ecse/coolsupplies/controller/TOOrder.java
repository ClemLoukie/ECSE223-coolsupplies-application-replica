/*PLEASE DO NOT EDIT THIS CODE*/
/*This code was generated using the UMPLE 1.35.0.7523.c616a4dce modeling language!*/

package ca.mcgill.ecse.coolsupplies.controller;

import java.util.List;

// line 44 "../../../../../../model.ump"
// line 99 "../../../../../../model.ump"
public class TOOrder
{

  //------------------------
  // MEMBER VARIABLES
  //------------------------

  //TOOrder Attributes
  private String parentName;
  private String studentName;
  private String status;
  private int orderNumber;
  private String date;
  private String level;
  private String authorizationCode;
  private String penaltyAuthorizationCode;
  private double totalPrice;
  private List<TOOrderItems> orderItems;

  //------------------------
  // CONSTRUCTOR
  //------------------------

  public TOOrder(String aParentName, String aStudentName, String aStatus, int aOrderNumber, String aDate, String aLevel, String aAuthorizationCode, String aPenaltyAuthorizationCode, double aTotalPrice, List<TOOrderItems> someItems )
  {
    parentName = aParentName;
    studentName = aStudentName;
    status = aStatus;
    orderNumber = aOrderNumber;
    date = aDate;
    level = aLevel;
    authorizationCode = aAuthorizationCode;
    penaltyAuthorizationCode = aPenaltyAuthorizationCode;
    totalPrice = aTotalPrice;
    orderItems = someItems;
  }

  //------------------------
  // INTERFACE
  //------------------------

  public String getParentName()
  {
    return parentName;
  }

  public String getStudentName()
  {
    return studentName;
  }

  public String getStatus()
  {
    return status;
  }

  public int getOrderNumber()
  {
    return orderNumber;
  }

  public String getDate()
  {
    return date;
  }

  public String getLevel()
  {
    return level;
  }

  public String getAuthorizationCode()
  {
    return authorizationCode;
  }

  public String getPenaltyAuthorizationCode()
  {
    return penaltyAuthorizationCode;
  }

  public double getTotalPrice()
  {
    return totalPrice;
  }
  
  public List<TOOrderItems> getOrderItems()
  {
	  return orderItems;
  }
  
  public void delete()
  {}


  public String toString()
  {
    return super.toString() + "["+
            "parentName" + ":" + getParentName()+ "," +
            "studentName" + ":" + getStudentName()+ "," +
            "status" + ":" + getStatus()+ "," +
            "orderNumber" + ":" + getOrderNumber()+ "," +
            "date" + ":" + getDate()+ "," +
            "level" + ":" + getLevel()+ "," +
            "authorizationCode" + ":" + getAuthorizationCode()+ "," +
            "penaltyAuthorizationCode" + ":" + getPenaltyAuthorizationCode()+ "," +
            "totalPrice" + ":" + getTotalPrice()+ "]";
  }
}
