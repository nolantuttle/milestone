package milestone1;

import java.util.ArrayList;

import java.util.Arrays;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;

import salables.Armor;
import salables.Health;
import salables.SalableProduct;
import salables.Weapon;

/**
 * The InventoryManager class manages the stores inventory using addition and removal method for SalableProduct manipulation
 */
public class InventoryManager
{
	
	private ArrayList<SalableProduct> inventory;
	
	/**
	 * this method populates the inventory using the FileService class which reads out.json
	 * out.json contains SalableProducts for the store to sell
	 * @param fileName accepts the name of the file to read JSON formated SalableProducts from
	 * @throws JSONException a custome exception to maintain encapsulation (temporary name)
	 * @return for error code implementation (0 if no problems)
	 * @throws JSONException this custom exception is thrown up to StoreFront for exception handling
	 */
	public int initialize(String fileName) throws JSONException
	{		
		try
		{
			List<SalableProduct> list = StoreService.readFromFile(fileName);
			this.inventory = new ArrayList<SalableProduct>(list);
			ServerThread thread = new ServerThread();
			thread.start();
		} 
		catch (JSONException e)
		{
			throw new JSONException(e, "");
		}
		
		// this writes all the existing products to out.json
		
		/*
		 * this.inventory = new ArrayList<SalableProduct>(); addStoreProduct(new
		 * Weapon("Sword", "Sharp, pokey", 9.99, 5, 10)); addStoreProduct(new
		 * Weapon("Big Sword", "Newer, better!", 23.99, 3, 15)); addStoreProduct(new
		 * Armor("Copper Chainmail", "Very shiny!", 50.00, 8, 2)); addStoreProduct(new
		 * Armor("Leather Pants", "Gets the job done", 27.49, 3,4)); addStoreProduct(new
		 * Health("Small Heart","Restores barely enough hearts", 15.00, 2, 4));
		 * addStoreProduct(new Health("Big Heart", "Pretty great!", 76.99, 13, 1));
		 * 
		 * SalableProduct jsonInventory[] = inventory.toArray(SalableProduct[]::new);
		 * StoreService.saveToFile("out.json", jsonInventory, true);
		 */
		  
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
	 * @param index takes an index parameter to know which salable to retrieve from the inventory
	 * @param quantity takes a quantity parameter from the user and retrieves that quantity of product from the inventory
	 * @return the salable returned is a clone of the one retrieved using the index parameter so that the changes made to it in the
	 * shoppingCart do not affect the version in the inventoryManager
	 */
	public SalableProduct removeStoreProduct(int index, int quantity) throws IndexOutOfBoundsException
	{
		SalableProduct salable = inventory.get(index);
		SalableProduct salableCopy = (SalableProduct)salable.clone();
		
		salableCopy.setQuantity(quantity);
		salable.setQuantity(salableCopy.getQuantity() - quantity);
		return salableCopy;
		
	}

	/**
	 * @return returns inventory member variable
	 */
	public ArrayList<SalableProduct> getInventory()
	{
		try
		{
			List<SalableProduct> list = StoreService.readFromFile("out.json");
		} 
		catch (JSONException e)
		{
			System.out.println("Something went wrong fetching the inventory file.");	// error message
		}
		return inventory;	
	}


}
