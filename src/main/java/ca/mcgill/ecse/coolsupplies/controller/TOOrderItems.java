/*PLEASE DO NOT EDIT THIS CODE*/
/*This code was generated using the UMPLE 1.35.0.7523.c616a4dce modeling language!*/

package ca.mcgill.ecse.coolsupplies.controller;

// line 59 "../../../../../../model.ump"
// line 111 "../../../../../../model.ump"
public class TOOrderItems
{

  //------------------------
  // MEMBER VARIABLES
  //------------------------

  //TOOrderItems Attributes
  private String quantity;
  private String itemName;
  private String gradeBundleName;
  private String price;
  private String discount;

  //------------------------
  // CONSTRUCTOR
  //------------------------

  public TOOrderItems(String aQuantity, String aItemName, String aGradeBundleName, String aPrice, String aDiscount)
  {
    quantity = aQuantity;
    itemName = aItemName;
    gradeBundleName = aGradeBundleName;
    price = aPrice;
    discount = aDiscount;
  }

  //------------------------
  // INTERFACE
  //------------------------

  public String getQuantity()
  {
    return quantity;
  }

  public String getItemName()
  {
    return itemName;
  }

  public String getGradeBundleName()
  {
    return gradeBundleName;
  }

  public String getPrice()
  {
    return price;
  }

  public String getDiscount()
  {
    return discount;
  }

  public void delete()
  {}


  public String toString()
  {
    return super.toString() + "["+
            "quantity" + ":" + getQuantity()+ "," +
            "itemName" + ":" + getItemName()+ "," +
            "gradeBundleName" + ":" + getGradeBundleName()+ "," +
            "price" + ":" + getPrice()+ "," +
            "discount" + ":" + getDiscount()+ "]";
  }
}


