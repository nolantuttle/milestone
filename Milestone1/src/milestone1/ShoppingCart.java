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
		for(int i = 0; i < this.cart.size(); i++)
		{
			if(this.cart.get(i).compareTo(salable) == 0)	// 1 is true when using overidden compareTo
			{
				this.cart.get(i).setQuantity(this.cart.get(i).getQuantity() + 1);
				return;
			}
		}
		
		if(this.cart.isEmpty())	// this if statement checks to see if the cart is 0 (just created)
		{
			this.cart.add(salable);	// this adds the parameter into the empty cart so this method has something to use compareTo on
			return;
		}
		
		// default case
		this.cart.add(salable);
	}
	
	/**
	 * @param salable removes a SalableProduct to the cart ArrayList
	 */
	public SalableProduct removeFromCart(int index)
	{
		SalableProduct salable = cart.get(index);
		SalableProduct salableCopy = (SalableProduct)salable.clone();
		int quantity = salable.getQuantity();
		salable.setQuantity(quantity-1);
		salableCopy.setQuantity(1);	// TODO this should be a new object with a quantity of 1, not the same with an edited quantity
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

}
