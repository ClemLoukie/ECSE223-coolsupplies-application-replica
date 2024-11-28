/*PLEASE DO NOT EDIT THIS CODE*/
/*This code was generated using the UMPLE 1.33.0.6934.a386b0a58 modeling language!*/

package ca.mcgill.ecse.coolsupplies.model;
import ca.mcgill.ecse.coolsupplies.model.BundleItem.PurchaseLevel;
import java.util.*;
import java.sql.Date;

// line 32 "../../../../../CoolSuppliesPersistence.ump"
// line 1 "../../../../../OrderStates.ump"
// line 42 "../../../../../CoolSupplies.ump"
public class Order
{

  //------------------------
  // STATIC VARIABLES
  //------------------------

  private static Map<Integer, Order> ordersByNumber = new HashMap<Integer, Order>();

  //------------------------
  // MEMBER VARIABLES
  //------------------------

  //Order Attributes
  private int number;
  private Date date;
  private PurchaseLevel level;
  private String authorizationCode;
  private String penaltyAuthorizationCode;

  //Order State Machines
  public enum Status { Started, Paid, Penalized, Prepared, PickedUp }
  private Status status;

  //Order Associations
  private Parent parent;
  private Student student;
  private CoolSupplies coolSupplies;
  private List<OrderItem> orderItems;

  //------------------------
  // CONSTRUCTOR
  //------------------------

  public Order(int aNumber, Date aDate, PurchaseLevel aLevel, Parent aParent, Student aStudent, CoolSupplies aCoolSupplies)
  {
    date = aDate;
    level = aLevel;
    authorizationCode = null;
    penaltyAuthorizationCode = null;
    if (!setNumber(aNumber))
    {
      throw new RuntimeException("Cannot create due to duplicate number. See http://manual.umple.org?RE003ViolationofUniqueness.html");
    }
    boolean didAddParent = setParent(aParent);
    if (!didAddParent)
    {
      throw new RuntimeException("Unable to create order due to parent. See http://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
    }
    boolean didAddStudent = setStudent(aStudent);
    if (!didAddStudent)
    {
      throw new RuntimeException("Unable to create order due to student. See http://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
    }
    boolean didAddCoolSupplies = setCoolSupplies(aCoolSupplies);
    if (!didAddCoolSupplies)
    {
      throw new RuntimeException("Unable to create order due to coolSupplies. See http://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
    }
    orderItems = new ArrayList<OrderItem>();
    setStatus(Status.Started);
  }

  //------------------------
  // INTERFACE
  //------------------------

  public boolean setNumber(int aNumber)
  {
    boolean wasSet = false;
    Integer anOldNumber = getNumber();
    if (anOldNumber != null && anOldNumber.equals(aNumber)) {
      return true;
    }
    if (hasWithNumber(aNumber)) {
      return wasSet;
    }
    number = aNumber;
    wasSet = true;
    if (anOldNumber != null) {
      ordersByNumber.remove(anOldNumber);
    }
    ordersByNumber.put(aNumber, this);
    return wasSet;
  }

  public boolean setDate(Date aDate)
  {
    boolean wasSet = false;
    date = aDate;
    wasSet = true;
    return wasSet;
  }

  public boolean setLevel(PurchaseLevel aLevel)
  {
    boolean wasSet = false;
    level = aLevel;
    wasSet = true;
    return wasSet;
  }

  public boolean setAuthorizationCode(String aAuthorizationCode)
  {
    boolean wasSet = false;
    authorizationCode = aAuthorizationCode;
    wasSet = true;
    return wasSet;
  }

  public boolean setPenaltyAuthorizationCode(String aPenaltyAuthorizationCode)
  {
    boolean wasSet = false;
    penaltyAuthorizationCode = aPenaltyAuthorizationCode;
    wasSet = true;
    return wasSet;
  }

  public int getNumber()
  {
    return number;
  }
  /* Code from template attribute_GetUnique */
  public static Order getWithNumber(int aNumber)
  {
    return ordersByNumber.get(aNumber);
  }
  /* Code from template attribute_HasUnique */
  public static boolean hasWithNumber(int aNumber)
  {
    return getWithNumber(aNumber) != null;
  }

  public Date getDate()
  {
    return date;
  }

  public PurchaseLevel getLevel()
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

  public String getStatusFullName()
  {
    String answer = status.toString();
    return answer;
  }

  public Status getStatus()
  {
    return status;
  }

  public boolean payForOrder(String authCode,Boolean forcePay)
  {
    boolean wasEventProcessed = false;
    
    Status aStatus = status;
    switch (aStatus)
    {
      case Started:
        if (!(isValidAuthCode(authCode)))
        {
        // line 10 "../../../../../OrderStates.ump"
          rejectAuthCode(authCode);
          setStatus(Status.Started);
          wasEventProcessed = true;
          break;
        }
        if (!(isGreaterThanZero(this.getOrderItems().size()))&&!forcePay)
        {
        // line 18 "../../../../../OrderStates.ump"
          rejectOrder(this.getNumber());
          setStatus(Status.Started);
          wasEventProcessed = true;
          break;
        }
        if ((isValidAuthCode(authCode)&&isGreaterThanZero(this.getOrderItems().size()))||forcePay)
        {
        // line 26 "../../../../../OrderStates.ump"
          doPayForOrder(authCode);
          setStatus(Status.Paid);
          wasEventProcessed = true;
          break;
        }
        break;
      case Paid:
        // line 114 "../../../../../OrderStates.ump"
        rejectPay("paid");
        setStatus(Status.Paid);
        wasEventProcessed = true;
        break;
      case Penalized:
        // line 164 "../../../../../OrderStates.ump"
        rejectPay("penalized");
        setStatus(Status.Penalized);
        wasEventProcessed = true;
        break;
      case Prepared:
        // line 232 "../../../../../OrderStates.ump"
        rejectPay("prepared");
        setStatus(Status.Prepared);
        wasEventProcessed = true;
        break;
      case PickedUp:
        // line 282 "../../../../../OrderStates.ump"
        rejectPay("picked up");
        setStatus(Status.PickedUp);
        wasEventProcessed = true;
        break;
      default:
        // Other states do respond to this event
    }

    return wasEventProcessed;
  }

  public boolean payOrderWithPenalty(String penaltyCode,String authCode)
  {
    boolean wasEventProcessed = false;
    
    Status aStatus = status;
    switch (aStatus)
    {
      case Started:
        // line 32 "../../../../../OrderStates.ump"
        rejectPenalty("started");
        setStatus(Status.Started);
        wasEventProcessed = true;
        break;
      case Paid:
        // line 120 "../../../../../OrderStates.ump"
        rejectPenalty("paid");
        setStatus(Status.Paid);
        wasEventProcessed = true;
        break;
      case Penalized:
        if (!(isValidPenaltyCode(penaltyCode)))
        {
        // line 172 "../../../../../OrderStates.ump"
          rejectPenaltyAuthCode(penaltyCode);
          setStatus(Status.Penalized);
          wasEventProcessed = true;
          break;
        }
        if (!(isValidAuthCode(authCode)))
        {
        // line 180 "../../../../../OrderStates.ump"
          rejectAuthCode(authCode);
          setStatus(Status.Penalized);
          wasEventProcessed = true;
          break;
        }
        if (isValidPenaltyCode(penaltyCode)&&isValidAuthCode(authCode))
        {
        // line 188 "../../../../../OrderStates.ump"
          doPayOrderWithPenalty(penaltyCode, authCode);
          setStatus(Status.Prepared);
          wasEventProcessed = true;
          break;
        }
        break;
      case Prepared:
        // line 238 "../../../../../OrderStates.ump"
        rejectPenalty("prepared");
        setStatus(Status.Prepared);
        wasEventProcessed = true;
        break;
      case PickedUp:
        // line 288 "../../../../../OrderStates.ump"
        rejectPenalty("picked up");
        setStatus(Status.PickedUp);
        wasEventProcessed = true;
        break;
      default:
        // Other states do respond to this event
    }

    return wasEventProcessed;
  }

  public boolean pickupOrder()
  {
    boolean wasEventProcessed = false;
    
    Status aStatus = status;
    switch (aStatus)
    {
      case Started:
        // line 38 "../../../../../OrderStates.ump"
        rejectPickup("started");
        setStatus(Status.Started);
        wasEventProcessed = true;
        break;
      case Paid:
        // line 126 "../../../../../OrderStates.ump"
        rejectPickup("paid");
        setStatus(Status.Paid);
        wasEventProcessed = true;
        break;
      case Penalized:
        // line 194 "../../../../../OrderStates.ump"
        rejectPickup("penalized");
        setStatus(Status.Penalized);
        wasEventProcessed = true;
        break;
      case Prepared:
        // line 244 "../../../../../OrderStates.ump"
        doPickupOrder();
        setStatus(Status.PickedUp);
        wasEventProcessed = true;
        break;
      case PickedUp:
        // line 294 "../../../../../OrderStates.ump"
        rejectPickup("picked up");
        setStatus(Status.PickedUp);
        wasEventProcessed = true;
        break;
      default:
        // Other states do respond to this event
    }

    return wasEventProcessed;
  }

  public boolean startSchoolYear()
  {
    boolean wasEventProcessed = false;
    
    Status aStatus = status;
    switch (aStatus)
    {
      case Started:
        // line 44 "../../../../../OrderStates.ump"
        doStartSchoolYear();
        setStatus(Status.Penalized);
        wasEventProcessed = true;
        break;
      case Paid:
        // line 132 "../../../../../OrderStates.ump"
        doStartSchoolYear();
        setStatus(Status.Prepared);
        wasEventProcessed = true;
        break;
      case Penalized:
        // line 200 "../../../../../OrderStates.ump"
        rejectStartSchoolYear();
        setStatus(Status.Penalized);
        wasEventProcessed = true;
        break;
      case Prepared:
        // line 250 "../../../../../OrderStates.ump"
        rejectStartSchoolYear();
        setStatus(Status.Prepared);
        wasEventProcessed = true;
        break;
      case PickedUp:
        // line 300 "../../../../../OrderStates.ump"
        rejectStartSchoolYear();
        setStatus(Status.PickedUp);
        wasEventProcessed = true;
        break;
      default:
        // Other states do respond to this event
    }

    return wasEventProcessed;
  }

  public boolean updateOrder(PurchaseLevel purchaseLevel,Student student)
  {
    boolean wasEventProcessed = false;
    
    Status aStatus = status;
    switch (aStatus)
    {
      case Started:
        if (!(isChildOfParent(student)))
        {
        // line 52 "../../../../../OrderStates.ump"
          rejectStudent(student.getName(), this.getParent().getEmail());
          setStatus(Status.Started);
          wasEventProcessed = true;
          break;
        }
        if (isChildOfParent(student))
        {
        // line 60 "../../../../../OrderStates.ump"
          doUpdateOrder(purchaseLevel, student);
          setStatus(Status.Started);
          wasEventProcessed = true;
          break;
        }
        break;
      case Paid:
        // line 138 "../../../../../OrderStates.ump"
        rejectUpdate("paid");
        setStatus(Status.Paid);
        wasEventProcessed = true;
        break;
      case Penalized:
        // line 206 "../../../../../OrderStates.ump"
        rejectUpdate("penalized");
        setStatus(Status.Penalized);
        wasEventProcessed = true;
        break;
      case Prepared:
        // line 256 "../../../../../OrderStates.ump"
        rejectUpdate("prepared");
        setStatus(Status.Prepared);
        wasEventProcessed = true;
        break;
      case PickedUp:
        // line 306 "../../../../../OrderStates.ump"
        rejectUpdate("picked up");
        setStatus(Status.PickedUp);
        wasEventProcessed = true;
        break;
      default:
        // Other states do respond to this event
    }

    return wasEventProcessed;
  }

  public boolean addItemToOrder(InventoryItem item,int quantity)
  {
    boolean wasEventProcessed = false;
    
    Status aStatus = status;
    switch (aStatus)
    {
      case Started:
        if (!(isGreaterThanZero(quantity)))
        {
        // line 68 "../../../../../OrderStates.ump"
          rejectQuantity(quantity);
          setStatus(Status.Started);
          wasEventProcessed = true;
          break;
        }
        if (isEmptyBundle(item))
        {
        // line 76 "../../../../../OrderStates.ump"
          rejectAddBundle();
          setStatus(Status.Started);
          wasEventProcessed = true;
          break;
        }
        if (isGreaterThanZero(quantity)&&!(isEmptyBundle(item)))
        {
        // line 84 "../../../../../OrderStates.ump"
          doAddItemToOrder(item, quantity);
          setStatus(Status.Started);
          wasEventProcessed = true;
          break;
        }
        break;
      case Paid:
        // line 144 "../../../../../OrderStates.ump"
        rejectAddItem("paid");
        setStatus(Status.Paid);
        wasEventProcessed = true;
        break;
      case Penalized:
        // line 212 "../../../../../OrderStates.ump"
        rejectAddItem("penalized");
        setStatus(Status.Penalized);
        wasEventProcessed = true;
        break;
      case Prepared:
        // line 262 "../../../../../OrderStates.ump"
        rejectAddItem("prepared");
        setStatus(Status.Prepared);
        wasEventProcessed = true;
        break;
      case PickedUp:
        // line 312 "../../../../../OrderStates.ump"
        rejectAddItem("picked up");
        setStatus(Status.PickedUp);
        wasEventProcessed = true;
        break;
      default:
        // Other states do respond to this event
    }

    return wasEventProcessed;
  }

  public boolean updateQuantityOfItemInOrder(OrderItem orderItem,int newQuantity)
  {
    boolean wasEventProcessed = false;
    
    Status aStatus = status;
    switch (aStatus)
    {
      case Started:
        if (!(isGreaterThanZero(newQuantity)))
        {
        // line 92 "../../../../../OrderStates.ump"
          rejectQuantity(newQuantity);
          setStatus(Status.Started);
          wasEventProcessed = true;
          break;
        }
        if (isGreaterThanZero(newQuantity))
        {
        // line 100 "../../../../../OrderStates.ump"
          doUpdateQuantityOfItemInOrder(orderItem, newQuantity);
          setStatus(Status.Started);
          wasEventProcessed = true;
          break;
        }
        break;
      case Paid:
        // line 150 "../../../../../OrderStates.ump"
        rejectUpdateItem("paid");
        setStatus(Status.Paid);
        wasEventProcessed = true;
        break;
      case Penalized:
        // line 218 "../../../../../OrderStates.ump"
        rejectUpdateItem("penalized");
        setStatus(Status.Penalized);
        wasEventProcessed = true;
        break;
      case Prepared:
        // line 268 "../../../../../OrderStates.ump"
        rejectUpdateItem("prepared");
        setStatus(Status.Prepared);
        wasEventProcessed = true;
        break;
      case PickedUp:
        // line 318 "../../../../../OrderStates.ump"
        rejectUpdateItem("picked up");
        setStatus(Status.PickedUp);
        wasEventProcessed = true;
        break;
      default:
        // Other states do respond to this event
    }

    return wasEventProcessed;
  }

  public boolean deleteItemFromOrder(OrderItem orderItem)
  {
    boolean wasEventProcessed = false;
    
    Status aStatus = status;
    switch (aStatus)
    {
      case Started:
        // line 106 "../../../../../OrderStates.ump"
        doDeleteItemFromOrder(orderItem);
        setStatus(Status.Started);
        wasEventProcessed = true;
        break;
      case Paid:
        // line 156 "../../../../../OrderStates.ump"
        rejectDeleteItem("paid");
        setStatus(Status.Paid);
        wasEventProcessed = true;
        break;
      case Penalized:
        // line 224 "../../../../../OrderStates.ump"
        rejectDeleteItem("penalized");
        setStatus(Status.Penalized);
        wasEventProcessed = true;
        break;
      case Prepared:
        // line 274 "../../../../../OrderStates.ump"
        rejectDeleteItem("prepared");
        setStatus(Status.Prepared);
        wasEventProcessed = true;
        break;
      case PickedUp:
        // line 324 "../../../../../OrderStates.ump"
        rejectDeleteItem("picked up");
        setStatus(Status.PickedUp);
        wasEventProcessed = true;
        break;
      default:
        // Other states do respond to this event
    }

    return wasEventProcessed;
  }

  private void setStatus(Status aStatus)
  {
    status = aStatus;
  }
  /* Code from template association_GetOne */
  public Parent getParent()
  {
    return parent;
  }
  /* Code from template association_GetOne */
  public Student getStudent()
  {
    return student;
  }
  /* Code from template association_GetOne */
  public CoolSupplies getCoolSupplies()
  {
    return coolSupplies;
  }
  /* Code from template association_GetMany */
  public OrderItem getOrderItem(int index)
  {
    OrderItem aOrderItem = orderItems.get(index);
    return aOrderItem;
  }

  public List<OrderItem> getOrderItems()
  {
    List<OrderItem> newOrderItems = Collections.unmodifiableList(orderItems);
    return newOrderItems;
  }

  public int numberOfOrderItems()
  {
    int number = orderItems.size();
    return number;
  }

  public boolean hasOrderItems()
  {
    boolean has = orderItems.size() > 0;
    return has;
  }

  public int indexOfOrderItem(OrderItem aOrderItem)
  {
    int index = orderItems.indexOf(aOrderItem);
    return index;
  }
  /* Code from template association_SetOneToMany */
  public boolean setParent(Parent aParent)
  {
    boolean wasSet = false;
    if (aParent == null)
    {
      return wasSet;
    }

    Parent existingParent = parent;
    parent = aParent;
    if (existingParent != null && !existingParent.equals(aParent))
    {
      existingParent.removeOrder(this);
    }
    parent.addOrder(this);
    wasSet = true;
    return wasSet;
  }
  /* Code from template association_SetOneToMany */
  public boolean setStudent(Student aStudent)
  {
    boolean wasSet = false;
    if (aStudent == null)
    {
      return wasSet;
    }

    Student existingStudent = student;
    student = aStudent;
    if (existingStudent != null && !existingStudent.equals(aStudent))
    {
      existingStudent.removeOrder(this);
    }
    student.addOrder(this);
    wasSet = true;
    return wasSet;
  }
  /* Code from template association_SetOneToMany */
  public boolean setCoolSupplies(CoolSupplies aCoolSupplies)
  {
    boolean wasSet = false;
    if (aCoolSupplies == null)
    {
      return wasSet;
    }

    CoolSupplies existingCoolSupplies = coolSupplies;
    coolSupplies = aCoolSupplies;
    if (existingCoolSupplies != null && !existingCoolSupplies.equals(aCoolSupplies))
    {
      existingCoolSupplies.removeOrder(this);
    }
    coolSupplies.addOrder(this);
    wasSet = true;
    return wasSet;
  }
  /* Code from template association_MinimumNumberOfMethod */
  public static int minimumNumberOfOrderItems()
  {
    return 0;
  }
  /* Code from template association_AddManyToOne */
  public OrderItem addOrderItem(int aQuantity, CoolSupplies aCoolSupplies, InventoryItem aItem)
  {
    return new OrderItem(aQuantity, aCoolSupplies, this, aItem);
  }

  public boolean addOrderItem(OrderItem aOrderItem)
  {
    boolean wasAdded = false;
    if (orderItems.contains(aOrderItem)) { return false; }
    Order existingOrder = aOrderItem.getOrder();
    boolean isNewOrder = existingOrder != null && !this.equals(existingOrder);
    if (isNewOrder)
    {
      aOrderItem.setOrder(this);
    }
    else
    {
      orderItems.add(aOrderItem);
    }
    wasAdded = true;
    return wasAdded;
  }

  public boolean removeOrderItem(OrderItem aOrderItem)
  {
    boolean wasRemoved = false;
    //Unable to remove aOrderItem, as it must always have a order
    if (!this.equals(aOrderItem.getOrder()))
    {
      orderItems.remove(aOrderItem);
      wasRemoved = true;
    }
    return wasRemoved;
  }
  /* Code from template association_AddIndexControlFunctions */
  public boolean addOrderItemAt(OrderItem aOrderItem, int index)
  {  
    boolean wasAdded = false;
    if(addOrderItem(aOrderItem))
    {
      if(index < 0 ) { index = 0; }
      if(index > numberOfOrderItems()) { index = numberOfOrderItems() - 1; }
      orderItems.remove(aOrderItem);
      orderItems.add(index, aOrderItem);
      wasAdded = true;
    }
    return wasAdded;
  }

  public boolean addOrMoveOrderItemAt(OrderItem aOrderItem, int index)
  {
    boolean wasAdded = false;
    if(orderItems.contains(aOrderItem))
    {
      if(index < 0 ) { index = 0; }
      if(index > numberOfOrderItems()) { index = numberOfOrderItems() - 1; }
      orderItems.remove(aOrderItem);
      orderItems.add(index, aOrderItem);
      wasAdded = true;
    } 
    else 
    {
      wasAdded = addOrderItemAt(aOrderItem, index);
    }
    return wasAdded;
  }

  public void delete()
  {
    ordersByNumber.remove(getNumber());
    Parent placeholderParent = parent;
    this.parent = null;
    if(placeholderParent != null)
    {
      placeholderParent.removeOrder(this);
    }
    Student placeholderStudent = student;
    this.student = null;
    if(placeholderStudent != null)
    {
      placeholderStudent.removeOrder(this);
    }
    CoolSupplies placeholderCoolSupplies = coolSupplies;
    this.coolSupplies = null;
    if(placeholderCoolSupplies != null)
    {
      placeholderCoolSupplies.removeOrder(this);
    }
    for(int i=orderItems.size(); i > 0; i--)
    {
      OrderItem aOrderItem = orderItems.get(i - 1);
      aOrderItem.delete();
    }
  }

  // line 34 "../../../../../CoolSuppliesPersistence.ump"
   public static  void reinitializeUniqueNumber(List<Order> orders){
    ordersByNumber.clear();
    for (Order order : orders) {
      ordersByNumber.put(order.getNumber(), order);
    }
  }


  /**
   * Transition Action Methods
   * Sets the authorization code for the order upon successful payment
   */
  // line 335 "../../../../../OrderStates.ump"
   private void doPayForOrder(String authorizationCode){
    this.setAuthorizationCode(authorizationCode);
  }


  /**
   * Starts the school year, moving the order to the next appropriate state
   */
  // line 340 "../../../../../OrderStates.ump"
   private void doStartSchoolYear(){
    return;
  }


  /**
   * Updates the order with a specified purchase level and student
   */
  // line 345 "../../../../../OrderStates.ump"
   private void doUpdateOrder(PurchaseLevel purchaseLevel, Student student){
    this.setStudent(student);
  this.setLevel(purchaseLevel);
  }


  /**
   * Adds an item to the order with the specified quantity
   */
  // line 351 "../../../../../OrderStates.ump"
   private void doAddItemToOrder(InventoryItem item, int quantity){
    getCoolSupplies().addOrderItem(quantity, this, item);
  }


  /**
   * Updates the quantity of an existing item in the order
   */
  // line 356 "../../../../../OrderStates.ump"
   private void doUpdateQuantityOfItemInOrder(OrderItem orderItem, int newQuantity){
    orderItem.setQuantity(newQuantity);
  }


  /**
   * Deletes an item from the order
   */
  // line 361 "../../../../../OrderStates.ump"
   private void doDeleteItemFromOrder(OrderItem orderItem){
    orderItem.delete();
  }


  /**
   * Sets both authorization and penalty authorization codes when paying with a penalty
   */
  // line 366 "../../../../../OrderStates.ump"
   private void doPayOrderWithPenalty(String penaltyCode, String authCode){
    this.setAuthorizationCode(authCode);
  this.setPenaltyAuthorizationCode(penaltyCode);
  }


  /**
   * Finalizes the order for pickup, transitioning it to the picked-up state
   */
  // line 372 "../../../../../OrderStates.ump"
   private void doPickupOrder(){
    return;
  }


  /**
   * Helper methods for guards
   * Validates if the penalty code is non-null, non-empty, and at least 4 characters
   */
  // line 379 "../../../../../OrderStates.ump"
   private Boolean isValidPenaltyCode(String code){
    return code != null && !code.equals("") && code.length() >= 4;
  }


  /**
   * Validates if the authorization code is non-null, non-empty, and at least 4 characters
   */
  // line 384 "../../../../../OrderStates.ump"
   private Boolean isValidAuthCode(String code){
    return code != null && !code.equals("") && code.length() >= 4;
  }


  /**
   * Checks if the specified student is a child of the parent associated with the order
   */
  // line 389 "../../../../../OrderStates.ump"
   private Boolean isChildOfParent(Student student){
    if (student == null) {
    return false;
  } else {
    return student.getParent().equals(this.getParent());
  }
  }


  /**
   * Checks if the specified quantity is greater than zero
   */
  // line 398 "../../../../../OrderStates.ump"
   private Boolean isGreaterThanZero(int quantity){
    return quantity > 0;
  }


  /**
   * Checks if the specified InventoryItem is a bundle and is empty
   */
  // line 403 "../../../../../OrderStates.ump"
   private Boolean isEmptyBundle(InventoryItem item){
    if (item instanceof GradeBundle) {
  	GradeBundle gradeBundle = (GradeBundle) item;
  	return gradeBundle.numberOfBundleItems() == 0;
  } else {
  	return false;
  }
  }


  /**
   * Reject methods
   * Throws an exception if the authorization code is invalid
   */
  // line 415 "../../../../../OrderStates.ump"
   private void rejectAuthCode(String authCode){
    throw new RuntimeException("Authorization code is invalid");
  }


  /**
   * Throws an exception if the penalty authorization code is invalid
   */
  // line 420 "../../../../../OrderStates.ump"
   private void rejectPenaltyAuthCode(String authCode){
    throw new RuntimeException("Penalty authorization code is invalid");
  }


  /**
   * Throws an exception if the order has no items
   */
  // line 425 "../../../../../OrderStates.ump"
   private void rejectOrder(int orderNumber){
    throw new RuntimeException("Order " + orderNumber + " has no items");
  }


  /**
   * Throws an exception if a penalty payment attempt is invalid for the order type
   */
  // line 430 "../../../../../OrderStates.ump"
   private void rejectPenalty(String orderType){
    throw new RuntimeException("Cannot pay penalty for a " + orderType + " order");
  }


  /**
   * Throws an exception if an attempt to pick up the order is invalid
   */
  // line 435 "../../../../../OrderStates.ump"
   private void rejectPickup(String orderType){
    if (orderType.equals("picked up")) {
    throw new RuntimeException("The order is already picked up");
  } else {
    throw new RuntimeException("Cannot pickup a " + orderType + " order");
  }
  }


  /**
   * Throws an exception if the student is not a child of the parent associated with the order
   */
  // line 444 "../../../../../OrderStates.ump"
   private void rejectStudent(String studentName, String parentEmail){
    throw new RuntimeException("Student " + studentName + " is not a child of the parent " + parentEmail + ".");
  }


  /**
   * Throws an exception if the specified quantity is not greater than zero
   */
  // line 449 "../../../../../OrderStates.ump"
   private void rejectQuantity(int quantity){
    throw new RuntimeException("Quantity must be greater than 0.");
  }


  /**
   * Throws an exception if adding bundle with no items to order
   */
  // line 454 "../../../../../OrderStates.ump"
   private void rejectAddBundle(){
    throw new RuntimeException("Cannot add empty bundle to order");
  }


  /**
   * Throws an exception if a payment attempt is invalid for the order type
   */
  // line 459 "../../../../../OrderStates.ump"
   private void rejectPay(String orderType){
    if (orderType.equals("paid")) {
    throw new RuntimeException("The order is already paid");
  } else {
    throw new RuntimeException("Cannot pay for a " + orderType + " order");
  }
  }


  /**
   * Throws an exception if an update attempt is invalid for the order type
   */
  // line 468 "../../../../../OrderStates.ump"
   private void rejectUpdate(String orderType){
    throw new RuntimeException("Cannot update a " + orderType + " order");
  }


  /**
   * Throws an exception if adding items is invalid for the order type
   */
  // line 473 "../../../../../OrderStates.ump"
   private void rejectAddItem(String orderType){
    throw new RuntimeException("Cannot add items to a " + orderType + " order");
  }


  /**
   * Throws an exception if updating items is invalid for the order type
   */
  // line 478 "../../../../../OrderStates.ump"
   private void rejectUpdateItem(String orderType){
    throw new RuntimeException("Cannot update items in a " + orderType + " order");
  }


  /**
   * Throws an exception if deleting items is invalid for the order type
   */
  // line 483 "../../../../../OrderStates.ump"
   private void rejectDeleteItem(String orderType){
    throw new RuntimeException("Cannot delete items from a " + orderType + " order");
  }


  /**
   * Throws an exception if attempting to start the school year on an already-started year
   */
  // line 488 "../../../../../OrderStates.ump"
   private void rejectStartSchoolYear(){
    throw new RuntimeException("The school year has already been started");
  }


  public String toString()
  {
    return super.toString() + "["+
            "number" + ":" + getNumber()+ "," +
            "authorizationCode" + ":" + getAuthorizationCode()+ "," +
            "penaltyAuthorizationCode" + ":" + getPenaltyAuthorizationCode()+ "]" + System.getProperties().getProperty("line.separator") +
            "  " + "date" + "=" + (getDate() != null ? !getDate().equals(this)  ? getDate().toString().replaceAll("  ","    ") : "this" : "null") + System.getProperties().getProperty("line.separator") +
            "  " + "level" + "=" + (getLevel() != null ? !getLevel().equals(this)  ? getLevel().toString().replaceAll("  ","    ") : "this" : "null") + System.getProperties().getProperty("line.separator") +
            "  " + "parent = "+(getParent()!=null?Integer.toHexString(System.identityHashCode(getParent())):"null") + System.getProperties().getProperty("line.separator") +
            "  " + "student = "+(getStudent()!=null?Integer.toHexString(System.identityHashCode(getStudent())):"null") + System.getProperties().getProperty("line.separator") +
            "  " + "coolSupplies = "+(getCoolSupplies()!=null?Integer.toHexString(System.identityHashCode(getCoolSupplies())):"null");
  }
}