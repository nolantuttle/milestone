package milestone1;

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
	store.initialize("out.json");	// defines all member variables and populates cart with some salables from out.json
	
	System.out.println("-----------------------------");
	System.out.println("Welcome to Nolan's Store Front!");	// Welcome message
	System.out.println("-----------------------------");
	
	do
	{
		
		store.showMenu();	// option menu
		Scanner scn = new Scanner(System.in);	// scn is the Scanner object for user input
		int userInput = scn.nextInt();	// this variable keeps track of the user's product selection
		int userQuantityInput;	// this variable keeps track of the quantity the user wants to return/receive
		switch(userInput)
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
			userInput = scn.nextInt();	// gets numerical input from the user
			
			if(userInput == 0)
			{
				break;	// case for if user wants to exit this menu
			}
			
			System.out.println("Type the quantity of product you wish to buy. ");
			userQuantityInput = scn.nextInt();
			// this runs when the userInput given does not match an available index in the inventory
			if(userInput <= 0 || userInput > store.getInventoryManager().getInventory().size())
			{
				System.out.println("The ID you entered is invalid.");
				System.out.println();
			}
			// when the inventory item is not available in the quantity specified by the user, this else if runs
			else if(store.getInventoryManager().getInventory().get(userInput-1).getQuantity() < userQuantityInput || userQuantityInput < 0)	
			{
				if(store.getInventoryManager().getInventory().get(userInput-1).getQuantity() == 0)
				{
					System.out.println("Out of stock");
				}
				else
				{
					System.out.println("Not enough product available.");
				}
				break;
	
			}
			else if(userQuantityInput == 0)
			{
				break;
			}
			// this only runs if no errors occur 
			// meaning the user got an available product and it is not out of stock and the quantity wanted is available
			else
			{
				store.cart.addToCart(store.getInventoryManager().removeStoreProduct((userInput - 1), userQuantityInput));	
				// removes the product from the inventoryManager at the correct index (userInput - 1)
				// also adds the correct quantity of the item to user's cart (userQuantityInput)
				break;
			}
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
			userInput = scn.nextInt(); 
			if(userInput == 0)
			{
				break;
			}
			
			System.out.println("-----------------------------");
			System.out.println("Type the amount of the item you wish to return.");
			userQuantityInput = scn.nextInt();
			
			for(int index = 0; index < store.cart.getCart().size(); index++)	// loops through the user's cart
			{
				if(store.cart.getCart().get(index).getIdentifier() == userInput)	// first matches up the identifier the user gave
				{
					// makes sure quantity is a good input
					if(userQuantityInput > store.cart.getCart().get(index).getQuantity() || userQuantityInput < 1)
					{
						System.out.println("Not enough product available.");
						break;
					}
					// if quantity is good and identifier matches, then the item is removed from cart and given back to inventory manager
					store.inventoryManager.addStoreProduct(store.cart.removeFromCart(index, userQuantityInput));
					break;
				}
				// this only runs if the loop found no matching IDS
				else if (index == store.cart.getCart().size() - 1)
				{
					System.out.println("The ID you entered is invalid.");
					System.out.println();
				}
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
			userInput = scn.nextInt();
			
			if(userInput == 0)
			{
				break;
			}
			
			System.out.println("-----------------------------");
			System.out.println("Type the quantity you wish to cancel.");
			System.out.println("-----------------------------");
			userQuantityInput = scn.nextInt();
			
			for(int index = 0; index < store.purchaseCart.getCart().size(); index++)
			{
				if(userInput == store.purchaseCart.getCart().get(index).getIdentifier())	// matches up identifier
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
