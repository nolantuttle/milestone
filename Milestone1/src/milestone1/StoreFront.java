package milestone1;

import java.util.Scanner;

import salables.Armor;
import salables.Health;
import salables.Weapon;

/**
 * this class contains the inventory manager and the user's cart, responsible for displaying the menus and accepting user input
 */
public final class StoreFront {

	private InventoryManager invMgr;
	private ShoppingCart cart;
	private User user;
	
	/**
	 * @return returns an integer for later error return implementation
	 */
	public int initialize()
	{
		this.invMgr = new InventoryManager();
		invMgr.initialize();
		this.cart = new ShoppingCart();
		this.user = new User(200);
		return 0;
	}
	
	/**
	 * @return returns the member variable invMgr of class type InventoryManager
	 */
	public InventoryManager getInventoryManager()
	{
		return this.invMgr;
	}
	
	/**
	 * @return returns the member variable cart
	 */
	public ShoppingCart getCart()
	{
		return this.cart;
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
	store.initialize();	// defines all member variables and populates cart with some salables
	
	System.out.println("-----------------------------");
	System.out.println("Welcome to Nolan's Store Front!");	// Welcome message
	System.out.println("-----------------------------");
	
	do
	{
		
		store.showMenu();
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
			clearConsole();
			for(int i = 0; i < store.getInventoryManager().getInventory().size(); i++)	// this loop displays the whole store's inventory
			{
			store.getInventoryManager().getInventory().get(i).showSalable(store.getInventoryManager().getInventory().get(i));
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
			if(userInput < 0 || userInput > store.getInventoryManager().getInventory().size())
			{
				System.out.println("The ID you entered is invalid.");
				System.out.println();
			}
			// when this following method returns the inventory product instead of what the user wanted, 
			// either no product is available or the user tries to take too much quantity
			else if(store.getInventoryManager().getInventory().get(userInput-1).getQuantity() < userQuantityInput)	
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
			// this only runs if no errors occur, meaning the user got an available product and it is not out of stock and the quantity wanted is available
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
			clearConsole();
			for(int i = 0; i < store.cart.getCart().size(); i++)
			{
				store.getCart().getCart().get(i).showSalable(store.cart.getCart().get(i));	// displays salable with specific sub-class attributes
			}
			System.out.println("-----------------------------");
			System.out.println("Type the ID of the item you wish to return. (0 to exit)");
			userInput = (scn.nextInt()); // 1 is subtracted to match cart arraylist index
			if(userInput == 0)
			{
				break;
			}
			
			// FIXME RETURNS BOTH PRODUCTS, WRONG QUANTITY MATH
			store.invMgr.addStoreProduct(store.cart.removeFromCart(userInput - 1));
			clearConsole();
			
			
		case 3:	// when the user inputs 3 after showMenu() is called,
			clearConsole();
			if((store.user.getMoney() - store.cart.checkout()) >= 0)
			{
				store.user.setMoney(store.user.getMoney() - store.cart.checkout());
				store.cart.getCart().clear();
				break;
			}
			else // if the user class has less money than 0 when total is subtracted from their balance
			{
				System.out.println("Insufficient funds");
				break;
			}
			
		
		case 4: 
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
		System.out.println("<1> Shop in the store");
		System.out.println("<2> See items in cart/return");
		System.out.println("<3> Checkout items in cart");
		System.out.println("<4> Quit");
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
