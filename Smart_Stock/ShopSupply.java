package Smart_Stock;

/**
 * Represents a supply used in the smoothie shop.
 * Stores the supply's cost per unit.
 * @author Emme Yee
 * Smart Stock - Final Project
 * Fall 2026
 */
public class ShopSupply extends InventoryItem {
private double costPerUnit;
	

/**
 * Creates a new shop supply.
 * @param name the supply's name
 * @param quantity the amount in stock
 * @param minimumQuantity the minimum amount to keep in stock
 * @param costPerUnit the cost of one unit
 */
public ShopSupply(String name, int quantity, int minimumQuantity, double costPerUnit) {
	super(name, quantity, minimumQuantity);
	this.costPerUnit = costPerUnit;
	}
	

/**
 * Gets the supply's cost per unit.
 * @return the cost per unit
 */
public double getCostPerUnit() {
	return costPerUnit;
	}

/**
 * Changes the supply's cost per unit.
 * @param costPerUnit the new cost per unit
 */
public void setCostPerUnit(double costPerUnit) {
	this.costPerUnit = costPerUnit;
	}

/**
 * Displays the supply's information.
 */
@Override
	public void displayDetails() {
	super.displayDetails();
	System.out.println("Cost Per Unit: $" + costPerUnit);

	}
	}
