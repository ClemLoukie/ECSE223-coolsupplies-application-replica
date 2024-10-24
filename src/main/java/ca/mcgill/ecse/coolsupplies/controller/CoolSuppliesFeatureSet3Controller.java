package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.List;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Item;

public class CoolSuppliesFeatureSet3Controller {
  
  public static String addItem(String name, int price) {
  
    if (name == null || name.trim().isEmpty()) {
      return "Error: Item name cannot be empty";
    }
    if (price < 0) {
      return "Error: Item price cannot be negative";
    }
  
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
  
    for (Item existingItem : coolSupplies.getItems()) {
      if (existingItem.getName().equals(name)) {
        return "Error: An item with the same name already exists";
      }
    }
  
    try {
      Item newItem = new Item(name, price, coolSupplies);
      coolSupplies.addItem(newItem);
    } catch (RuntimeException e) {
      return e.getMessage();
    }
  
    return "Success: Item added.";
  }

  public static String updateItem(String name, String newName, int newPrice) {

    if (newName == null || newName.trim().isEmpty()) {
      return "Error: New item name cannot be empty";
    }
    if (newPrice < 0) {
      return "Error: New item price cannot be negative";
    }

    Item item = findItemByName(name);
    if (item == null) {
      return "Error: Item with the specified name does not exist";
    }

    try {
      item.setName(newName);
      item.setPrice(newPrice);
    } catch (RuntimeException e) {
      return e.getMessage();
    }

    return "";
  }

  public static String deleteItem(String name) {

    Item item = findItemByName(name);
    if (item == null) {
      return "Error: Item with the specified name does not exist.";
    }

    try {
      item.delete();
    } catch (RuntimeException e) {
      return e.getMessage();
    }

    return "";
  }

  public static TOItem getItem(String name) {

    Item item = findItemByName(name);
    if (item == null) {
      return null;
    }
    
    return new TOItem(item.getName(), item.getPrice());
  }

  public static List<TOItem> getItems() {

    List<TOItem> itemList = new ArrayList<>();
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    
    for (Item item : coolSupplies.getItems()) {
      itemList.add(new TOItem(item.getName(), item.getPrice()));
    }

    return itemList;
  }

  // ____________________________________Helper Functions____________________________________

  private static Item findItemByName(String name) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    
    for (Item item : coolSupplies.getItems()) {
      if (item.getName().equals(name)) {
        return item;
      }
    }

    return null;
  }

}
