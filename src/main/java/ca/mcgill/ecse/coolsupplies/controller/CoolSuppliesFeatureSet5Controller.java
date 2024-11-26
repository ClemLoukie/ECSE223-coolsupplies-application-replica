package ca.mcgill.ecse.coolsupplies.controller;

import java.util.List;
import java.util.ArrayList;

import ca.mcgill.ecse.coolsupplies.application.CoolSuppliesApplication;
import ca.mcgill.ecse.coolsupplies.model.CoolSupplies;
import ca.mcgill.ecse.coolsupplies.model.GradeBundle;
import ca.mcgill.ecse.coolsupplies.model.BundleItem;
import ca.mcgill.ecse.coolsupplies.model.Item;
import ca.mcgill.ecse.coolsupplies.persistence.CoolSuppliesPersistence;

public class CoolSuppliesFeatureSet5Controller {

  public static String addBundleItem(int quantity, String level, String itemName, String bundleName) {

    if (level == null || level.trim().isEmpty()) {
      return "The purchase level cannot be empty.";
    }

    if (itemName == null || itemName.trim().isEmpty()) {
      return "The item name cannot be empty.";
    }

    if (bundleName == null || bundleName.trim().isEmpty()) {
      return "The bundle name cannot be empty.";
    }

    if (quantity <= 0) {
      return "The quantity must be greater than 0.";
    }

    try {

      GradeBundle gradeBundle = findBundleByName(bundleName);
      if (gradeBundle == null) {
        return "The grade bundle does not exist.";
      }

      Item item = findItemByName(itemName);
      if (item == null) {
        return "The item does not exist.";
      }

      if (findBundleItemByName(gradeBundle, itemName) != null) {
        return "The item already exists for the bundle.";
      }

      BundleItem.PurchaseLevel purchaseLevel = getPurchaseLevel(level);
      if (purchaseLevel == null) {
        return "The level must be Mandatory, Recommended, or Optional.";
      }

      new BundleItem(quantity, purchaseLevel, CoolSuppliesApplication.getCoolSupplies(), gradeBundle, item);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());

    } catch (Exception e) {
      return e.getMessage();
    }

    return "";
  }

  public static String updateBundleItem(String itemName, String bundleName, int newQuantity, String newLevel) {

    if (newLevel == null || newLevel.trim().isEmpty()) {
      return "The purchase level cannot be empty.";
    }

    if (itemName == null || itemName.trim().isEmpty()) {
      return "The item name cannot be empty.";
    }

    if (bundleName == null || bundleName.trim().isEmpty()) {
      return "The bundle name cannot be empty.";
    }

    if (newQuantity <= 0) {
      return "The quantity must be greater than 0.";
    }

    try {

      GradeBundle gradeBundle = findBundleByName(bundleName);
      if (gradeBundle == null) {
        return "The grade bundle does not exist.";
      }

      BundleItem bundleItemToUpdate = findBundleItemByName(gradeBundle, itemName);
      if (bundleItemToUpdate == null) {
        return "The bundle item does not exist for the grade bundle.";
      }

      BundleItem.PurchaseLevel newPurchaseLevel = getPurchaseLevel(newLevel);
      if (newPurchaseLevel == null) {
        return "The level must be Mandatory, Recommended, or Optional.";
      }

      bundleItemToUpdate.setQuantity(newQuantity);
      bundleItemToUpdate.setLevel(newPurchaseLevel);
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());

    } catch (Exception e) {
      return e.getMessage();
    }

    CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    return "";
  }

  public static String deleteBundleItem(String itemName, String bundleName) {

    if (itemName == null || itemName.trim().isEmpty()) {
      return "The item name cannot be empty.";
    }

    if (bundleName == null || bundleName.trim().isEmpty()) {
      return "The bundle name cannot be empty.";
    }

    try {

      GradeBundle gradeBundle = findBundleByName(bundleName);
      if (gradeBundle == null) {
        return "The grade bundle does not exist.";
      }

      BundleItem bundleItemToDelete = findBundleItemByName(gradeBundle, itemName);
      if (bundleItemToDelete == null) {
        return "The bundle item does not exist.";
      }

      bundleItemToDelete.delete();
      CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());

    } catch (Exception e) {
      return e.getMessage();
    }

    CoolSuppliesPersistence.save(CoolSuppliesApplication.getCoolSupplies());
    return "";
  }

  public static TOBundleItem getBundleItem(String itemName, String bundleName) {

    if (itemName == null || itemName.trim().isEmpty()) {
      return null;
    }

    if (bundleName == null || bundleName.trim().isEmpty()) {
      return null;
    }

    GradeBundle gradeBundle = findBundleByName(bundleName);
    if (gradeBundle == null) {
      return null;
    }

    BundleItem bundleItem = findBundleItemByName(gradeBundle, itemName);
    if (bundleItem == null) {
      return null;
    }

    return new TOBundleItem(bundleItem.getQuantity(), bundleItem.getLevel().toString(), bundleItem.getItem().getName(),
        gradeBundle.getName());
  }

  // returns all bundle items of a bundle
  public static List<TOBundleItem> getBundleItems(String bundleName) {

    List<TOBundleItem> bundleItemsList = new ArrayList<>();

    if (bundleName == null || bundleName.trim().isEmpty()) {
      return bundleItemsList;
    }

    GradeBundle gradeBundle = findBundleByName(bundleName);
    if (gradeBundle == null) {
      return bundleItemsList;
    }

    for (BundleItem bundleItem : gradeBundle.getBundleItems()) {
      bundleItemsList.add(new TOBundleItem(bundleItem.getQuantity(), bundleItem.getLevel().toString(),
          bundleItem.getItem().getName(), gradeBundle.getName()));
    }

    return bundleItemsList;
  }

  // _______________ HELPER FUNCTIONS _______________

  private static BundleItem.PurchaseLevel getPurchaseLevel(String level) {
    switch (level.toLowerCase()) {
    case "mandatory":
      return BundleItem.PurchaseLevel.Mandatory;
    case "recommended":
      return BundleItem.PurchaseLevel.Recommended;
    case "optional":
      return BundleItem.PurchaseLevel.Optional;
    default:
      return null;
    }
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

  private static Item findItemByName(String name) {
    CoolSupplies coolSupplies = CoolSuppliesApplication.getCoolSupplies();
    for (Item item : coolSupplies.getItems()) {
      if (item.getName().equals(name)) {
        return item;
      }
    }
    return null;
  }

  private static BundleItem findBundleItemByName(GradeBundle bundle, String itemName) {
    for (BundleItem bundleItem : bundle.getBundleItems()) {
      if (bundleItem.getItem().getName().equals(itemName)) {
        return bundleItem;
      }
    }
    return null;
  }
}
