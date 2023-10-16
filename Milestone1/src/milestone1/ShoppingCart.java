package milestone1;

import java.util.ArrayList;

import salables.SalableProduct;

/**
 * Stores an ArrayList for all of the user's SalableProducts
 */
public class ShoppingCart
{
	private ArrayList<SalableProduct> cart;
	
	/**
	 * @param salable adds a new SalableProduct to the cart ArrayList
	 */
	public void addToCart(SalableProduct salable)
	{
		for(int i = 0; i < this.cart.size(); i++)
		{
			if(this.cart.get(i).compareTo(salable) == 0)	// 1 is true when using overidden compareTo
			{
				this.cart.get(i).setQuantity(this.cart.get(i).getQuantity() + 1);
				return;
			}
			else if(i == this.cart.size() - 1)	// this runs when the loop has exhausted all possible salable comparisons
			{
				this.cart.add(salable);
			}
		}
		
		if(this.cart.isEmpty())	// this if statement checks to see if the cart is 0 (just created)
		{
			this.cart.add(salable);	// this adds the parameter into the empty cart so this method has something to use compareTo on
			return;
		}
		
	}
	
	/**
	 * @param salable removes a SalableProduct to the cart ArrayList
	 */
	public SalableProduct removeFromCart(int index, int quantity)
	{
		SalableProduct salable = cart.get(index);
		SalableProduct salableCopy = (SalableProduct)salable.clone();
		int stock = salable.getQuantity();
		
		salableCopy.setQuantity(quantity);
		salable.setQuantity(stock -quantity);
		return salableCopy;
	}
	
	/**
	 * @return this method iterates through all items in the cart, multiplies their price by the quantity and
	 * returns a total price as a double.
	 */
	public double checkout()
	{
		double total = 0;
		for(int i = 0; i < cart.size(); i++)
		{
			total += (cart.get(i).getPrice() * cart.get(i).getQuantity());
		}
		return total;
	}
	
	/**
	 * @return Returns the member variable cart
	 */
	public ArrayList<SalableProduct> getCart() {
		return cart;
	}

	/**
	 * initializes all carts needed for the store to operate
	 */
	public int initialize()
	{
		this.cart = new ArrayList<SalableProduct>();
		return 0;
		
	}

}
