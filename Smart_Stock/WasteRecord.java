
package Smart_Stock;
/**
 * Represents a record of wasted inventory.
 * Stores the item name, quantity wasted, and estimated cost.
 * @author Emme Yee
 * Smart Stock - Final Project
 * Fall 2026
 */

public class WasteRecord extends InventoryItem {

private String itemName;
private int quantityWasted;
private double estimatedCost;

/**
 * Creates a new waste record.
 * @param name the item's name
 * @param quantity the item's quantity
 * @param minimumQuantity the minimum quantity
 * @param itemName the name of the wasted item
 * @param quantityWasted the amount wasted
 * @param estimatedCost the estimated cost of the waste
 */
public WasteRecord(String name, int quantity, int minimumQuantity, String itemName, int quantityWasted, double estimatedCost) {
super(name, quantity, minimumQuantity);
this.itemName = itemName;
this.quantityWasted = quantityWasted;
this.estimatedCost = estimatedCost;
}

/**
 * Gets the estimated cost of the waste.
 * @return the estimated cost
 */
public double getEstimatedCost() {
    return estimatedCost;
}

/**
 * Gets the name of the wasted item.
 * @return the item name
 */
public String getItemName() {
	return itemName;
}

/**
 * Gets the quantity wasted.
 * @return the quantity wasted
 */
public int getQuantityWasted() {
        return quantityWasted;
}

/**
 * Changes the quantity wasted.
 * @param quantityWasted the new quantity wasted
 */
public void setQuantityWasted(int quantityWasted) {
        this.quantityWasted = quantityWasted;
}

}
