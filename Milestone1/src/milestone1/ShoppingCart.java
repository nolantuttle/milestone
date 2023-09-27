package milestone1;

import java.util.ArrayList;

import salables.SalableProduct;

/**
 * Stores an ArrayList for all of the user's SalableProducts
 */
public class ShoppingCart 
{
	private ArrayList<SalableProduct> cart = new ArrayList<SalableProduct>();
	
	/**
	 * @param salable adds a new SalableProduct to the cart ArrayList
	 */
	public void addToCart(SalableProduct salable)
	{
		cart.add(salable);
	}
	
	/**
	 * @param salable removes a SalableProduct to the cart ArrayList
	 */
	public void removeFromCart(SalableProduct salable)
	{
		cart.remove(salable);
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

}
