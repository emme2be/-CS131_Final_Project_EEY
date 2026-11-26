package Smart_Stock;

/**
 * Stores an item using a generic type.
 * @author Emme Yee
 * Smart Stock - Final Project
 * Fall 2026
 */

public class ItemContainer<T> {
private T item;


/**
 * Creates a container for an item.
 * @param item the item to store
 */
public ItemContainer(T item) {
	this.item = item;
	}

/**
 * Gets the stored item.
 * @return the stored item
 */
public T getItem() {
	return item;
	}
	
/**
 * Changes the stored item.
 * @param item the new item
 */
public void setItem(T item) {
	this.item = item;
	}	
	}
