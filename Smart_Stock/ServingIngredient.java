package Smart_Stock;

/**
 * Represents a food ingredient in the smoothie shop.
 * Stores the expiration date and cost per unit.
 * @author Emme Yee
 * Smart Stock - Final Project
 * Fall 2026
 */

public class ServingIngredient extends InventoryItem {
private String expirationDate;
private double costPerUnit;
	
/**
 * Creates a new serving ingredient.
 * @param name the ingredient's name
 * @param quantity the amount in stock
 * @param minimumQuantity the minimum amount to keep in stock
 * @param expirationDate the ingredient's expiration date
 * @param costPerUnit the cost of one unit
 */
public ServingIngredient(String name, int quantity, int minimumQuantity, String expirationDate, double costPerUnit) {
	super(name, quantity, minimumQuantity); //calls the parent class constructor that already uses this for these variables
	this.expirationDate = expirationDate;
	this.costPerUnit = costPerUnit;
	
	}

/**
 * Gets the ingredient's expiration date.
 * @return the expiration date
 */
public String getExpirationDate() {
	return expirationDate;
	}

/**
 * Gets the ingredient's cost per unit.
 * @return the cost per unit
 */
public double getCostPerUnit() {
	return costPerUnit;
	}

/**
 * Changes the ingredient's expiration date.
 * @param expirationDate the new expiration date
 */
public void setExpirationDate(String expirationDate) {
	this.expirationDate = expirationDate;
	}
	
/**
 * Changes the ingredient's cost per unit.
 * @param costPerUnit the new cost per unit
 */
public void setCostPerUnit(double costPerUnit) {
	this.costPerUnit = costPerUnit;
	}

/**
 * Displays the ingredient's expiration date and cost.
 */
@Override 
public void displayDetails() { 
	super.displayDetails();
	System.out.println("Expiration date: " + expirationDate);
	System.out.println("Cost Per Unit: $" + costPerUnit);
	}
}
	
	