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
	
	/**
	 * initialize method populates InventoryManager with hard-coded products
	 * @return is for later error code implementation
	 */
	public int initialize()
	{
		this.inventory = new ArrayList<SalableProduct>();
		addStoreProduct(new Weapon("Sword", "Sharp, pokey", 9.99, 5, 10));
		addStoreProduct(new Weapon("Big Sword", "Newer, better!", 23.99, 3, 15));
		addStoreProduct(new Armor("Copper Chainmail", "Very shiny!", 50.00, 8, 2));
		addStoreProduct(new Armor("Leather Pants", "Gets the job done", 27.49, 3, 4));
		addStoreProduct(new Health("Small Heart", "Restores barely enough hearts", 15.00, 2, 4));
		addStoreProduct(new Health("Big Heart", "Pretty great!", 76.99, 13, 1));
		return 0;
	}
	
	/**
	 * @param salable takes a salable parameter and adds it to the store's inventory
	 * increments quantity if item is already in stock and exists in inventory
	 */
	public void addStoreProduct(SalableProduct salable)
	{
		
		for(int i = 0; i < this.inventory.size(); i++)
		{
			if(this.inventory.get(i).compareTo(salable) == 0)	// 0 is true when using overidden compareTo
			{
				this.inventory.get(i).setQuantity(this.inventory.get(i).getQuantity() + 1);
				break;
			}
			else if(i == (this.inventory.size() - 1))	// this runs when the loop has exhausted all possible salable comparisons
			{
				this.inventory.add(salable);
			}
		}
		
		if(this.inventory.isEmpty())	// this if statement checks to see if the inventory is 0 (just created)
		{
			this.inventory.add(salable);	// this adds the parameter into the empty inventory so this method has something to use compareTo on
			return;
		}
		
	}
	
	/**
	 * 
	 * @param index takes an index parameter to know which salable to retrieve from the inventory
	 * @param quantity takes a quantity parameter from the user and retrieves that quantity of product from the inventory
	 * @return the salable returned is a clone of the one retrieved using the index parameter so that the changes made to it in the
	 * shoppingCart do not affect the version in the inventoryManager
	 */
	public SalableProduct removeStoreProduct(int index, int quantity)
	{
		SalableProduct salable = inventory.get(index);
		SalableProduct salableCopy = (SalableProduct)salable.clone();
		int stock = salableCopy.getQuantity();
		
		salableCopy.setQuantity(quantity);
		salable.setQuantity(stock - quantity);
		return salableCopy;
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
