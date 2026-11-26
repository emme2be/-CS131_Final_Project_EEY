package Smart_Stock;

/**
 * Represents an item in the smoothie shop's inventory.
 * Stores the item's name, quantity, and minimum quantity.
 * @author Emme Yee
 * Smart Stock - Final Project
 * Fall 2026
 */

public class InventoryItem {
private String name;
private int quantity;
private int minimumQuantity;

/**
 * Creates a new inventory item.
 * @param name the item's name
 * @param quantity the amount in stock
 * @param minimumQuantity the minimum amount to keep in stock
 */
public InventoryItem(String name, int quantity, int minimumQuantity) {
	this.name = name;
	setQuantity(quantity);
	this.minimumQuantity = minimumQuantity;
	}

/**
 * Checks if the item is low in stock.
 * @return true if the quantity is at or below the minimum
 */
public boolean isLowStock() {
	return quantity <= minimumQuantity;
	}

/**
 * Displays the item's information (the item, its quantity, and minimum quantity)
 */
public void displayDetails() {
	System.out.println("Item: " + name);
	System.out.println("Quantity: "+ quantity);
	System.out.println("Minimum Quantity: " + minimumQuantity);
	}

/**
 * Gets the item's name.
 * @return the item's name
 */
public String getName() {
	return name;
	}

/**
 * Gets the item's quantity.
 * @return the current quantity
 */
public int getQuantity() {
	return quantity;
	}

/**
 * Gets the minimum quantity for the item.
 * @return the minimum quantity
 */
public int getMinimumQuantity() {
	return minimumQuantity;
	}

/**
 * Changes the item's name.
 * @param name the new item name
 */
public void setName(String name) {
	this.name = name;
	}

/**
 * Changes the item's quantity.
 * @param quantity the new quantity
 * @throws IllegalArgumentException if the quantity is negative
 */
public void setQuantity(int quantity) {
    if (quantity < 0) {
    throw new IllegalArgumentException("Quantity cannot be negative.");
    } else {
    this.quantity = quantity;
    }
	}

/**
 * Changes the minimum quantity for the item.
 * @param minimumQuantity the new minimum quantity
 */
public void setMinimumQuantity(int minimumQuantity) {
	this.minimumQuantity = minimumQuantity;
	}
	}



