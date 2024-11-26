package ca.mcgill.ecse.coolsupplies.controller;

import java.util.ArrayList;
import java.util.List;
import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.Item;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;

public class CoolSuppliesFeatureSet3Controller {

  public static String addItem(String name, int price) {

    if (name == null || name.trim().isEmpty()) {
      return "The name must not be empty.";
    }
    if (price < 0) {
      return "The price must be greater than or equal to 0.";
    }

    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();

    for (Item existingItem : coolSupplies.getItems()) {
      if (existingItem.getName().equals(name)) {
        return "The name must be unique.";
      }
    }

    try {
      Item newItem = new Item(name, price, coolSupplies);
      coolSupplies.addItem(newItem);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (Exception e) {
      return e.getMessage();
    }

    return "";
  }

  public static String updateItem(String name, String newName, int newPrice) {

    if (newName == null || newName.trim().isEmpty()) {
      return "The name must not be empty.";
    }
    if (newPrice < 0) {
      return "The price must be greater than or equal to 0.";
    }

    Item item = findItemByName(name);
    if (item == null) {
      return "The item does not exist.";
    }
    
    Item existingItemWithNewName = findItemByName(newName);
    if (existingItemWithNewName != null && !existingItemWithNewName.equals(item)) {
        return "The name must be unique.";
    }

    try {
      item.setName(newName);
      item.setPrice(newPrice);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (Exception e) {
      return e.getMessage();
    }

    return "";
  }

  public static String deleteItem(String name) {

    Item item = findItemByName(name);
    if (item == null) {
      return "The item does not exist.";
    }

    try {
      item.delete();
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    } catch (Exception e) {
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
