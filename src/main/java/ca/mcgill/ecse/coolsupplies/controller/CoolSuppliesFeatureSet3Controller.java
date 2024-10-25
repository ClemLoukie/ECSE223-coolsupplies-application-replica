package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.List;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Item;

public class CoolSuppliesFeatureSet3Controller {

  public static String addItem(String name, int price) {

    if (name == null || name.trim().isEmpty()) {
      return "The item name cannot be empty.";
    }
    if (price < 0) {
      return "The item price cannot be negative.";
    }

    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();

    for (Item existingItem : coolSupplies.getItems()) {
      if (existingItem.getName().equals(name)) {
        return "An item with the same name already exists.";
      }
    }

    try {
      Item newItem = new Item(name, price, coolSupplies);
      coolSupplies.addItem(newItem);
    } catch (IllegalArgumentException e) {
      return e.getMessage();
    }

    return "Item added successfully.";
  }

  public static String updateItem(String name, String newName, int newPrice) {

    if (newName == null || newName.trim().isEmpty()) {
      return "The new item name cannot be empty.";
    }
    if (newPrice < 0) {
      return "The new item price cannot be negative.";
    }

    Item item = findItemByName(name);
    if (item == null) {
      return "The item with the specified name does not exist.";
    }

    try {
      item.setName(newName);
      item.setPrice(newPrice);
    } catch (IllegalArgumentException e) {
      return e.getMessage();
    }

    return "Item updated successfully.";
  }

  public static String deleteItem(String name) {

    Item item = findItemByName(name);
    if (item == null) {
      return "The item with the specified name does not exist.";
    }

    try {
      item.delete();
    } catch (IllegalArgumentException e) {
      return e.getMessage();
    }

    return "Item deleted successfully.";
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
    
    if (name == null || name.trim().isEmpty()) {
      return null;
    }

    for (Item item : coolSupplies.getItems()) {
      if (item.getName().equals(name)) {
        return item;
      }
    }

    return null;
  }

}

