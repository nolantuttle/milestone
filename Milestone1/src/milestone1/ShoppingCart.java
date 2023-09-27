package milestone1;

import java.util.ArrayList;

import salables.SalableProduct;

public class ShoppingCart 
{
	private ArrayList<SalableProduct> cart = new ArrayList<SalableProduct>();
	
	/**
	 * @param just takes a salable parameter and adds it to cart arraylist
	 */
	public void addToCart(SalableProduct salable)
	{
		cart.add(salable);
	}
	
	/**
	 * @param just takes a salable parameter and removes it from cart arraylist
	 */
	public void removeFromCart(SalableProduct salable)
	{
		cart.remove(salable);
	}
	
	/**
	 * 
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
	 * Getter method for cart
	 * @return Returns the member variable cart
	 */
	public ArrayList<SalableProduct> getCart() {
		return cart;
	}

}
