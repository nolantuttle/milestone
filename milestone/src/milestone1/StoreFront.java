package milestone1;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import salables.Armor;
import salables.Health;
import salables.SalableProduct;
import salables.Weapon;

/**
 * this class contains the inventory manager and the user's cart, responsible for displaying the menus and accepting user input
 */
public final class StoreFront {

	private InventoryManager inventoryManager;
	private ShoppingCart cart;
	private ShoppingCart purchaseCart;
	private User user;
	
	/**
	 * @param fileName accepts a JSON file name to read from to populate InventoryManager
	 * @return returns an integer for later error return implementation
	 */
	public int initialize(String fileName)
	{
		this.inventoryManager = new InventoryManager();
		try
		{
			inventoryManager.initialize(fileName);
		} 
		catch (JSONException e)	// a catch for the custom exception
		{
		System.out.println("An error has occured trying to read the store's inventory.");
		System.exit(0);	// kills the program
		}
		
		this.cart = new ShoppingCart();
		this.purchaseCart = new ShoppingCart();
		cart.initialize();
		purchaseCart.initialize();
		this.user = new User(200);
		return 0;
	}
	
	/**
	 * @return returns the member variable invMgr of class type InventoryManager
	 */
	public InventoryManager getInventoryManager()
	{
		return this.inventoryManager;
	}
	
	/**
	 * @return returns the member variable cart
	 */
	public ShoppingCart getCart()
	{
		return this.cart;
	}
	
	/**
	 * @return returns the member variable purchaseCart
	 */
	public ShoppingCart getPurchaseCart()
	{
		return purchaseCart;
	}
	
	/**
	 * @return returns the member variable user
	 */
	public User getUser()
	{
		return this.user;
	}
	
	
	/**
	 * @param args main method
	 */
	public static void main(String[] args) {
		
	Boolean storeOpen = true;	// while this is true, the menu will display and store will run
	StoreFront store = new StoreFront();	
	
	System.out.println("-----------------------------");
	System.out.println("Welcome to Nolan's Store Front!");	// Welcome message
	System.out.println("-----------------------------");
	
	store.initialize("out.json");	// defines all member variables and populates cart with some salables from out.json
	
	do
	{
		
		Collections.sort(store.getInventoryManager().getInventory()); // Initial inventory sory based on name, then price in ascending order
		store.showMenu();	// option menu
		Scanner scn = new Scanner(System.in);	// scn is the Scanner object for user input
		int userIndexInput = scn.nextInt();	// this variable keeps track of the user's product selection
		int userIndex = 0;	// this variable is the index found by comparing the ID the user gives to what the store has
		int userQuantityInput;	// this variable keeps track of the quantity the user wants to return/receive
		switch(userIndexInput)
		{
		/**
		 *  for the first case, the store inventory is looped through showing all items. an input is accepted
		 *  and matched with an index in the inventorymanager's inventory to add to cart
		 */
		case 1: // when the user inputs 1 after showMenu() is called,
			Collections.sort(store.getInventoryManager().getInventory()); // Sorts the store's inventory in ascending order based on name, then price
			clearConsole();
			
			for(int i = 0; i < store.getInventoryManager().getInventory().size(); i++)	// gets and displays whole inventory
			{
				store.getInventoryManager().getInventory().get(i).showSalable();
				System.out.println("-----------------------------");
			}
			
			System.out.println("Type the ID of the item you wish to buy. (0 to exit)");
			userIndexInput = scn.nextInt();	// gets numerical input from the user
			
			if(userIndexInput == 0) // case for if user wants to exit this menu
				break;
			
			
			for(int i = 0; i < store.inventoryManager.getInventory().size(); i++)
			{
				if(userIndexInput == store.inventoryManager.getInventory().get(i).getIdentifier())	// searches through to find right ID
				{
					userIndex = i;	// sets index to the correct ID item
				}
			}
			
			System.out.println("Type the quantity of product you wish to buy. ");
			userQuantityInput = scn.nextInt();
			
			// checks if quantity given is within the valid range of possible quantities
			if(userQuantityInput > 0 && userQuantityInput <= store.getInventoryManager().getInventory().get(userIndex).getQuantity())
			{
				try 
				{
					store.cart.addToCart(store.getInventoryManager().removeStoreProduct(userIndex, userQuantityInput));
				}
				catch(IndexOutOfBoundsException e)
				{
					System.out.println("The ID you entered is invalid.");
					break;
				}
			}
			// this runs if quantity is not within valid range
			else
			{
				System.out.println("The quantity you entered is invalid.");
			}
			
			System.out.println();
			break;
			
		/**
		*  for this case, it is a replica of the first case except it loops through the carts inventory which is a member
		*  variable of the user. when an input is given, a method for deleting the item from the cart is run as well as a
		*  method for adding +1 to the quantity of that identical item in the store which is matched by name
		*/
		case 2:
			Collections.sort(store.cart.getCart(), Collections.reverseOrder()); // Sorts the cart's inventory in descending order based on name, then price
			clearConsole();
			for(int i = 0; i < store.cart.getCart().size(); i++)
			{
				store.getCart().getCart().get(i).showSalable();	// displays salable with specific sub-class attributes
			}
			System.out.println("-----------------------------");
			System.out.println("Type the ID of the item you wish to return. (0 to exit)");
			userIndexInput = scn.nextInt(); 
			if(userIndexInput == 0)	// case where user wants to exit the menu
				break;
			
			userIndex = 0;	// this is the ACTUAL index that the user wants to retrieve, found by finding correct identifier
			
			for(int i = 0; i < store.cart.getCart().size(); i++)
			{
				if(userIndexInput == store.cart.getCart().get(i).getIdentifier())	// searches through to find right ID
				{
					userIndex = i;	// sets index to the correct ID item
				}
			}
			
			System.out.println("-----------------------------");
			System.out.println("Type the amount of the item you wish to return.");
			userQuantityInput = scn.nextInt();
			
			// checks if quantity given is within the valid range of possible quantities
			if(userQuantityInput > 0 && userQuantityInput <= store.cart.getCart().get(userIndex).getQuantity())
			{
				try 
				{
					store.inventoryManager.addStoreProduct(store.cart.removeFromCart(userIndex, userQuantityInput));
				}
				catch(IndexOutOfBoundsException e)
				{
					System.out.println("The ID you entered is invalid.");
				}
			}
			else
			{
				System.out.println("The Quantity you entered is invalid.");
			}
			
			clearConsole();
			break;
			
		case 3:	// when the user inputs 3 after showMenu() is called, purchases items in cart
			clearConsole();
			if((store.user.getMoney() - store.cart.getCartTotal()) >= 0)
			{
				store.user.setMoney(store.user.getMoney() - store.cart.getCartTotal());
				for(int index = 0; index < store.cart.getCart().size(); index++)	// goes through the cart and adds purchases to the purchase history
				{
					store.purchaseCart.addToCart(store.cart.getCart().get(index));
				}
				store.cart.getCart().clear(); // empties the user's cart
				break;
			}
			else // if the user class has less money than 0 when total is subtracted from their balance
			{
				System.out.println("Insufficient funds");
				break;
			}
			
		case 4:
			System.out.println("Purchased Items:");
			
			for(int index = 0; index < store.purchaseCart.getCart().size(); index++)
			{
				store.purchaseCart.getCart().get(index).showSalable();
			}
			
			System.out.println("-----------------------------");
			System.out.println("Type the ID of the item you wish to cancel the purchase for. (0 to exit)");
			System.out.println("-----------------------------");
			userIndexInput = scn.nextInt();
			
			if(userIndexInput == 0)
			{
				break;
			}
			
			System.out.println("-----------------------------");
			System.out.println("Type the quantity you wish to cancel.");
			System.out.println("-----------------------------");
			userQuantityInput = scn.nextInt();
			
			for(int index = 0; index < store.purchaseCart.getCart().size(); index++)
			{
				if(userIndexInput == store.purchaseCart.getCart().get(index).getIdentifier())	// matches up identifier
				{
					// makes sure quantity is a good input
					if(userQuantityInput > store.purchaseCart.getCart().get(index).getQuantity() || userQuantityInput < 1)
					{
						System.out.println("Not enough product available.");
						break;
					}
					// this returns the products at the specified quantity to the inventory manager
					store.inventoryManager.addStoreProduct(store.purchaseCart.removeFromCart(index, userQuantityInput));
					// this returns the price of the canceled products to the user's balance
					store.user.setMoney(store.user.getMoney() + (store.purchaseCart.getCart().get(index).getPrice() * userQuantityInput));
					break;
				}
			}
			
			break;
		
		case 5: 
			storeOpen = false;
			scn.close();
			System.exit(0);	// kills the program
			break;
		
		default:
			System.out.println("Invalid option, please try again.");
			clearConsole();
		}
	} while(storeOpen);
	}
	
	/**
	 * prints a menu for the user to the console
	 */
	public void showMenu()
	{
		System.out.printf("%s %2$.2f", "Balance: $",user.getMoney());
		System.out.println();
		System.out.println("<1> Shop in the Store");
		System.out.println("<2> View Cart/Return Item");
		System.out.println("<3> Checkout Items in Cart");
		System.out.println("<4> Return Purchased Items");
		System.out.println("<5> Quit");
	}
	
	/**
	 * prints 10 empty lines with a for loop to clear the screen for clarity.
	 */
	public static void clearConsole()
	{
		for(int i = 0; i <= 10; i++)
		{
			System.out.println();
		}
	}
	
}
