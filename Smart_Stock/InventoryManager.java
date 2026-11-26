
package Smart_Stock;

import java.util.ArrayList;

/**
 * Manages the smoothie shop's inventory and waste records.
 * @author Emme Yee
 * Smart Stock - Final Project
 * Fall 2026
 */

public class InventoryManager {

private ArrayList<InventoryItem> items;
private ArrayList<ServingIngredient> ingredients;
private ArrayList<WasteRecord> wasteRecords;

/**
 * Creates empty inventory and waste lists.
 */
public InventoryManager() {
	items = new ArrayList<InventoryItem>();
    wasteRecords = new ArrayList<WasteRecord>();
    ingredients = new ArrayList<ServingIngredient>();
    }

/**
 * Adds an item to the inventory.
 * @param item the item to add
 */
public void addItem(InventoryItem item) {
    items.add(item);
    }

/**
 * Adds a serving ingredient to the inventory.
 * @param ingredient the ingredient to add
 */
public void addServingIngredient(ServingIngredient ingredient) {
    items.add(ingredient);
    ingredients.add(ingredient);

}
/**
 * Checks if an item exists the inventory.
 * @param name the name to search for
 * @return true if the item is found
 */
public boolean findItem(String name) {
	for (int i = 0; i < items.size(); i++) {
    if (items.get(i).getName().equalsIgnoreCase(name)) {
    return true;
    }
    }
    return false;
    }

/**
 * Finds and returns an inventory item.
 * @param name the name of the item
 * @return the item if found, or null if not found
 */
public InventoryItem getItem(String name) {
	for (int i = 0; i < items.size(); i++) {
    if (items.get(i).getName().equalsIgnoreCase(name)) {
    return items.get(i);
    }
    }
    return null;
    }

/**
 * Updates an item's quantity.
 * @param name the name of the item
 * @param quantity the new quantity
 */
public void updateQuantity(String name, int quantity) {
	for (int i = 0; i < items.size(); i++) {
    if (items.get(i).getName().equalsIgnoreCase(name)) {
    items.get(i).setQuantity(quantity);
    return;
    }
    }
    }

/**
 * Finds all items that are low in stock.
 * @return a list of low-stock items
 */
public ArrayList<InventoryItem> getLowStockItems() {
       ArrayList<InventoryItem> lowStockItems = new ArrayList<InventoryItem>();

    for (int i = 0; i < items.size(); i++) {
    if (items.get(i).isLowStock()) {
    lowStockItems.add(items.get(i));
    }
    }
        return lowStockItems;
    }

/**
 * Adds a waste record to the list.
 * @param record the waste record to add
 */
public void recordWaste(WasteRecord record) {
	wasteRecords.add(record);
    }

/**
 * Displays all inventory items.
 */
public void viewInventory() {
    System.out.println("\n******* CURRENT INVENTORY *******");
    
    for (int i = 0; i < items.size(); i++) {
    items.get(i).displayDetails();
    System.out.println();
    }
    }

/**
 * Displays expiration dates for food ingredients.
 */
public void viewExpirationReminders() {
    System.out.println("\n******* EXPIRATION REMINDERS *******");
    
    for (int i = 0; i < ingredients.size(); i++) {
    System.out.println(ingredients.get(i).getName() + " expires on " +
    ingredients.get(i).getExpirationDate());

    }

}

/**
 * Displays the inventory and waste report.
 */
public void generateReport() {
    System.out.println("******* INVENTORY REPORT *******");
    System.out.println("\nINVENTORY ITEMS:");
    
    for (int i = 0; i < items.size(); i++) {
    items.get(i).displayDetails();
    System.out.println();
    }
    System.out.println("******* WASTE RECORDS *******");

    for (int i = 0; i < wasteRecords.size(); i++) {
    wasteRecords.get(i).displayDetails();
    System.out.println("Item Wasted: " + wasteRecords.get(i).getItemName());
    System.out.println("Quantity Wasted: " + wasteRecords.get(i).getQuantityWasted());
    System.out.println("Estimated Cost: " + wasteRecords.get(i).getEstimatedCost());
    System.out.println();
    }
    }
    }
