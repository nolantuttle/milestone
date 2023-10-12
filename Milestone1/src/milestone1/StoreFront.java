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
	public InventoryManager getInvMgr()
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
		int uInput = scn.nextInt();	// uInput is the variable used for what the user types in
		switch(uInput)
		{
		/**
		 *  for the first case, the store inventory is looped through showing all items. an input is accepted
		 *  and matched with an index in the inventorymanager's inventory to add to cart
		 */
		case 1: // when the user inputs 1 after showMenu() is called,
			for(int i = 0; i < store.getInvMgr().getInventory().size(); i++)
			{
			store.getInvMgr().getInventory().get(i).showSalable(store.getInvMgr().getInventory().get(i));
			System.out.println("-----------------------------");
			}
			System.out.println("Type the ID of the item you wish to buy. (0 to exit)");
			uInput = scn.nextInt();
			if(uInput == 0)
			{
				break;
			}
			else if(store.getInvMgr().getInventory().get(uInput - 1).getQuantity() == 0)	// this checks if the store has no quantity of the item
			{
				System.out.println("Out of stock.");	// error message
				break;
			}
			else
			{
				// FIXME figure out how to increment the quantity instead of adding a new salable to user's cart
				store.cart.addToCart(store.getInvMgr().removeStoreProduct(uInput - 1));	// removes the product from the inventoryManager at the correct index
				// also adds the item to user's cart
			}
			
			break;
		/**
		*  for this case, it is a replica of the first case except it loops through the carts inventory which is a member
		*  variable of the user. when an input is given, a method for deleting the item from the cart is run as well as a
		*  method for adding +1 to the quantity of that identical item in the store which is matched by name
		*/
		case 2:
			for(int i = 0; i < store.cart.getCart().size(); i++)
			{
				store.getCart().getCart().get(i).showSalable(store.cart.getCart().get(i));	// displays salable with specific sub-class attributes
			}
			System.out.println("Type the ID of the item you wish to return. (0 to exit)");
			uInput = (scn.nextInt()); // 1 is subtracted to match cart arraylist index
			if(uInput == 0)
			{
				break;
			}
			
			for(int i = 0; i < store.cart.getCart().size(); i++)
			{
				if (store.getInvMgr().getInventory().get(i).getIdentifier() == (i+1)) // identifier for salables starts at 1, so index needs extra 1
				{
					store.getInvMgr().addStoreProduct(store.cart.getCart().get(i));	// calls the addStoreProduct method which will compare the store's items and increment the correct one
					store.cart.removeFromCart(store.cart.getCart().get(i));	// removes the item from StoreFront's cart
				}
			}
				
				break;
			
			
		case 3:	// when the user inputs 3 after showMenu() is called,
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
		}
	} while(storeOpen);
	}
	
	
}
