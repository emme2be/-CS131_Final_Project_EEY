package Smart_Stock;
import java.util.Scanner;
import java.util.ArrayList;


/**
 * Runs the Smart Stock inventory management program.
 * Displays the menu and handles user choices.
 * @author Emme Yee
 * Smart Stock - Final Project
 * Fall 2026
 */
public class Application {
	
/**
 * Starts the program and displays the main menu.
 * @param args command-line arguments
 */
public static void main(String [] args) {
	Scanner input = new Scanner(System.in);
    InventoryManager manager = new InventoryManager();

    ServingIngredient bananas = new ServingIngredient("Bananas", 20, 5, "11/10/2026", 0.50);
    ServingIngredient milk = new ServingIngredient("Milk", 3, 10, "11/08/2026", 2.00);
    ShopSupply cups = new ShopSupply("Cups", 500, 100, 0.08);

    manager.addServingIngredient(bananas);
    manager.addServingIngredient(milk);
    manager.addItem(cups);
    
    ItemContainer<InventoryItem> container = new ItemContainer<InventoryItem>(bananas);
    System.out.println("Stored item: " + container.getItem().getName());

int choice = 0;

while (choice != 9) {
    clear();
    displayMenu();
    choice = input.nextInt();

    if (choice == 1) {
            manager.viewInventory();
        }
    else if (choice == 2) {
            addInventoryItem(input, manager);
        }
        else if (choice == 3) {
            searchInventory(input, manager);
        }
        else if (choice == 4) {
            updateInventory(input, manager);
        }
        else if (choice == 5) {
            viewLowStock(manager);
        }
        else if (choice == 6) {
            manager.viewExpirationReminders();
        }
        else if (choice == 7) {
            recordWaste(input, manager);
        }
        else if (choice == 8) {
            manager.generateReport();
        }
        else if (choice != 9) {
            System.out.println("Invalid choice. Please try again.");
        }

        if (choice != 9) {
            pause(input);
        }
    }

    System.out.println("Thank you for using Smart Stock!");
    input.close();
}


/**
 * Displays the available menu options.
 */
public static void displayMenu() {
System.out.println("\n========== SMART STOCK ==========");
System.out.println("1. View Inventory");
System.out.println("2. Add Inventory Item");
System.out.println("3. Search Inventory");
System.out.println("4. Update Item Quantity");
System.out.println("5. View Low Stock Items");
System.out.println("6. View Expiration Reminders");
System.out.println("7. Record Wasted Items");
System.out.println("8. Generate Inventory Report");
System.out.println("9. Exit");
System.out.print("Please enter your choice: ");
}



/**
 * Adds a new ingredient or supply to the inventory.
 * @param input the scanner used to get user input
 * @param manager the inventory manager
 */
public static void addInventoryItem(Scanner input, InventoryManager manager) {
    System.out.println("Enter item type (1 for Serving Ingredient, 2 for Shop Supply):");
    int itemType = input.nextInt();
    input.nextLine(); // 

    System.out.print("Enter item name (bananas, strawberries, milk, yogurt, cups, lids, straws): ");
    String name = input.nextLine();

    System.out.println("Enter quantity:");
    int quantity = input.nextInt();

    System.out.println("Enter minimum quantity:");
    int minimumQuantity = input.nextInt();

    try {
    if (itemType == 1) {
    input.nextLine();
    System.out.println("Enter expiration date (MM/dd/yyyy):");
    String expirationDate = input.nextLine();

    System.out.println("Enter cost per unit:");
    double cost = input.nextDouble();

    ServingIngredient newIngredient = new ServingIngredient(name, quantity, minimumQuantity, expirationDate, cost);
    manager.addServingIngredient(newIngredient);
    System.out.println("Serving ingredient successfully added!");
    }
    else if (itemType == 2) {
    System.out.println("Enter cost per unit:");
    double cost = input.nextDouble();

    ShopSupply newSupply = new ShopSupply(name, quantity, minimumQuantity, cost);
    manager.addItem(newSupply);
    System.out.println("Shop supply successfully added!");
    }
    else {
    System.out.println("Invalid item type."); // if user enters a value besides 1 or 2
    }
    }
    catch (IllegalArgumentException e) {
    System.out.println("Error: " + e.getMessage());
    }
    }



/**
 * Searches the inventory for an item by name.
 * @param input the scanner used to get user input
 * @param manager the inventory manager
 */
public static void searchInventory(Scanner input, InventoryManager manager) {
    input.nextLine();
    System.out.print("Enter item name to search (bananas, strawberries, milk, yogurt, cups, lids, straws): ");
    String searchName = input.nextLine();

    if (manager.findItem(searchName)) {
    System.out.println("\nItem found!");
    manager.getItem(searchName).displayDetails();
    }
    else {
    System.out.println("Item not found.");
    }
    }


/**
 * Updates the quantity of an inventory item.
 * @param input the scanner used to get user input
 * @param manager the inventory manager
 */
public static void updateInventory(Scanner input, InventoryManager manager) {
    input.nextLine();
    System.out.print("Enter item name (bananas, strawberries, milk, yogurt, cups, lids, straws): ");
    String updateName = input.nextLine();

    if (manager.findItem(updateName)) {
    System.out.println("Enter the new quantity:");
    int newQuantity = input.nextInt();

    try {
    manager.updateQuantity(updateName, newQuantity);
    System.out.println("Quantity successfully updated!");
    }
    catch (IllegalArgumentException e) {
    System.out.println("Error: " + e.getMessage());
    }
    }
    else {
    System.out.println("Item not found.");
    }
    }


/**
 * Displays all items that are low in stock.
 * @param manager the inventory manager
 */
public static void viewLowStock(InventoryManager manager) {
    System.out.println("\n******* LOW STOCK ITEMS *******");
    ArrayList<InventoryItem> lowStockItems = manager.getLowStockItems();

    if (lowStockItems.size() == 0) {
    System.out.println("No items are currently low on stock.");
    }
    else {
    for (int i = 0; i < lowStockItems.size(); i++) {
    lowStockItems.get(i).displayDetails();
    System.out.println();
    }
    }
    }


/**
 * Records wasted inventory and updates the item quantity.
 * @param input the scanner used to get user input
 * @param manager the inventory manager
 */
public static void recordWaste(Scanner input, InventoryManager manager) {
    input.nextLine();
    System.out.print("Enter item name (bananas, strawberries, milk, yogurt, cups, lids, straws): ");
    String wasteName = input.nextLine();

    if (manager.findItem(wasteName)) {
    InventoryItem foundItem = manager.getItem(wasteName);

    System.out.println("Enter the quantity wasted:");
    int quantityWasted = input.nextInt();

    if (quantityWasted > 0 && quantityWasted <= foundItem.getQuantity()) {
    System.out.println("Enter the estimated cost of the waste:");
    double estimatedCost = input.nextDouble();

    WasteRecord record = new WasteRecord(foundItem.getName(), foundItem.getQuantity(), foundItem.getMinimumQuantity(), foundItem.getName(), quantityWasted, estimatedCost);
    manager.recordWaste(record);
    manager.updateQuantity(wasteName, foundItem.getQuantity() - quantityWasted);
    System.out.println("Waste successfully recorded!");
    }
    else {
    System.out.println("Invalid quantity wasted.");
    }
    }
    else {
    System.out.println("Item not found.");
    }
    }
public static void clear() {
    // Move the cursor to the top-left corner, clear the screen,
    // and clear the lines that scrolled off the screen.
    System.out.print("\033[H\033[2J\033[3J");
    System.out.flush();
}
public static void pause(Scanner input) {
    System.out.println("\nPress Enter to continue...");
    input.nextLine();
    input.nextLine();
}
}
 
