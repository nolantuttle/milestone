package milestone1;

import java.util.Scanner;

import salables.SalableProduct;

public class StoreFront {

	private InventoryManager invMgr;
	private ShoppingCart cart;
	private User user;
	
	/**
	 * default initializes itself with some items for testing purposes. the last parameter determines quantity
	 */
	public StoreFront()
	{
		this.invMgr = new InventoryManager();
		this.cart = new ShoppingCart();
		this.user = new User(200);
		invMgr.addNewProduct(new SalableProduct("Apples", "Red, juicy", 0.99), 10);
		invMgr.addNewProduct(new SalableProduct("Romaine Lettuce", "Leafy, green", 5.49), 3);
		
	}
	
	public InventoryManager getInvMgr()
	{
		return this.invMgr;
	}
	
	public ShoppingCart getCart()
	{
		return this.cart;
	}
	
	public User getUser()
	{
		return this.user;
	}
	
	/**
	 * prints a menu for the user to the console
	 */
	public void showMenu()
	{
		System.out.println("Balance: $" + user.getMoney());
		System.out.println("<1> Shop in the store");
		System.out.println("<2> See items in cart/return");
		System.out.println("<3> Checkout items in cart");
		System.out.println("<4> Quit");
	}
	
	/**
	 * 
	 * @param salable
	 */
	public void showSalable(SalableProduct salable)
	{
		System.out.println("Item ID: " + (salable.getIdentifier()));
		System.out.println("Product Name: " + salable.getName());
		System.out.println("Description: " + salable.getDescription());
		System.out.println("Price: $" + salable.getPrice());
		System.out.println("Quantity: " + salable.getQuantity());
		System.out.println("------------------------------");
	}
	
	public static void main(String[] args) {
		
	Boolean storeOpen = true;	// while this is true, the menu will display and store will run
	StoreFront store = new StoreFront();
	
	do
	{
		store.showMenu();
		Scanner scn = new Scanner(System.in);
		int uInput = scn.nextInt();
		switch(uInput)
		{
		/**
		 *  for the first case, the store inventory is looped through showing all items. an input is accepted
		 *  and matched with an index in the inventorymanager's inventory to add to cart
		 */
		case 1: 
			for(int i = 0; i < store.getInvMgr().getInventory().size(); i++)
			{
			store.showSalable(store.getInvMgr().getInventory().get(i));
			}
			System.out.println("Type the number of the item you wish to buy. (0 to exit)");
			uInput = scn.nextInt();
			if(uInput == 0)
			{
				break;
			}
			else if(store.getInvMgr().getInventory().get(uInput).getQuantity() == 0)
			{
				System.out.println("Out of stock.");
				break;
			}
			else
			{
				store.cart.addToCart(store.getInvMgr().removeProduct(uInput - 1));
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
				store.showSalable(store.cart.getCart().get(i));
			}
			System.out.println("Type the number of the item you wish to return. (0 to exit)");
			uInput = (scn.nextInt() - 1); // 1 is subtracted to match cart arraylist index
			if(uInput == -1)
			{
				break;
			}
			else
			{
				// calls a return product method to give the store back the item and then removes it from the cart
				store.getInvMgr().returnProduct(store.invMgr.getInventory().get(uInput));
				store.cart.removeFromCart(store.cart.getCart().get(uInput));
			}
			break;
			
		case 3:
			
			store.user.setMoney(store.user.getMoney() - store.cart.checkout());
			break;
		
		case 4: storeOpen = false;
			scn.close();
		}
	} while(storeOpen);
	
	
	
	}
	
	
}
