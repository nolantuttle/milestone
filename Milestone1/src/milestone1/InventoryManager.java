package milestone1;

import java.util.ArrayList;

import salables.SalableProduct;

/**
 * 
 * @author try to create correct logic for quantity math when messing with salables
 *
 */
public class InventoryManager {
	
	private ArrayList<SalableProduct> inventory = new ArrayList<SalableProduct>();
	
	/**
	 * 
	 * @param salable takes a salable parameter and adds it to the store's inventory
	 * @param quantity sets the quantity of the salable parameter that was added using this method
	 */
	public void addNewProduct(SalableProduct salable, int quantity)
	{
		salable.setQuantity(quantity);	// sets quantity of the salableProduct
		inventory.add(salable);	// adds the parameter to the inventoryManager's inventory
	}
	
	/**
	 * 
	 * @param idx takes an index parameter to know which salable to retrieve from the inventoryManager's inventory
	 * @return	the salable returned is a clone of the one retrieved using the index parameter so that the changes made to it in the
	 * shoppingCart do not affect the version in the inventoryManager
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
	 * @param salable takes a salableProduct parameter, runs through a loop and checks if name is same as one of the products in the store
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
