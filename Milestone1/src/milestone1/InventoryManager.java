package milestone1;

import java.util.ArrayList;

import salables.Armor;
import salables.Health;
import salables.SalableProduct;
import salables.Weapon;

/**
 * 
 * @author try to create correct logic for quantity math when messing with salables
 *
 */
public class InventoryManager 
{
	
	private ArrayList<SalableProduct> inventory;
	
	//TODO fix inventory initialization
	/**
	 * initialize method populates InventoryManager with hard-coded products
	 * @return is for later error code implementation
	 */
	public int initialize()
	{
		this.inventory = new ArrayList<SalableProduct>();
		addNewProduct(new Weapon("Sword", "Sharp, pokey", 9.99, 20, 10));
		addNewProduct(new Weapon("Big Sword", "Newer, better!", 23.99, 15, 3));
		addNewProduct(new Armor("Copper Chainmail", "Very shiny!", 50.00, 8, 2));
		addNewProduct(new Armor("Leather Pants", "Gets the job done", 27.49, 3, 4));
		addNewProduct(new Health("Small Heart", "Restores barely enough hearts", 15.00, 2, 4));
		addNewProduct(new Health("Big Heart", "Pretty great!", 76.99, 13, 1));
		return 0;
	}
	
	/**
	 * 
	 * @param salable takes a salable parameter and adds it to the store's inventory
	 * @param quantity sets the quantity of the salable parameter that was added using this method
	 * FIXME make sure the quantity calculation here is fixed, should not be done like this
	 */
	public void addNewProduct(SalableProduct salable)
	{
		this.inventory.add(salable);	// adds the parameter to the inventoryManager's inventory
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
		salableCopy.setQuantity(1);	// TODO this should be a new object with a quantity of 1, not the same with an edited quantity
		return salableCopy;
	}
	
	/**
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
	public ArrayList<SalableProduct> getInventory() 
	{
		return inventory;	
	}

}
