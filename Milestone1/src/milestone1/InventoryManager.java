package milestone1;

import java.util.ArrayList;

/**
 * 
 * @author try to create correct logic for quantity math when messing with salables
 *
 */
public class InventoryManager {
	
	private ArrayList<SalableProduct> inventory = new ArrayList<SalableProduct>();
	
	/**
	 * @param just takes a salable parameter and adds it to the store's inventory
	 */
	public void addNewProduct(SalableProduct salable, int quantity)
	{
		salable.setQuantity(quantity);
		inventory.add(salable);
	}
	
	/**
	 * @param takes an index parameter to know which salable to clone
	 * @return returns the cloned version of the salable so that it can be placed into cart
	 */
	public SalableProduct removeProduct(int idx)
	{
		SalableProduct salable = inventory.get(idx);
		SalableProduct salableCopy = (SalableProduct)salable.clone();
		int quantity = salable.getQuantity();
		salable.setQuantity(quantity-1);
		salableCopy.setQuantity(1);
		return salableCopy;
	}
	
	/**
	 * 
	 * @param takes a salable parameter, runs through a loop and checks if name is same as one of the products in the store
	 * if it is, then it raises the quantity of that item by 1.
	 */
	public void returnProduct(SalableProduct salable)
	{
		for (int i = 0; i < inventory.size(); i++)
		{
			if (salable.getName() == inventory.get(i).getName())
			{
				inventory.get(i).setQuantity(inventory.get(i).getQuantity() + 1);
			}
		}
	}

	/**
	 * 
	 * @return returns inventory member variable
	 */
	public ArrayList<SalableProduct> getInventory() {
		return inventory;
	}

}
