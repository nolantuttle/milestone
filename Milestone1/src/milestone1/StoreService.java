package milestone1;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import salables.Armor;
import salables.Health;
import salables.SalableProduct;
import salables.Weapon;

/**
 * This class reads and writes using the Jackson library to interpret JSON
 */
public class StoreService
{
	/**
	 * This method writes the properties of a SalableProduct to a JSON output file
	 * @param fileName takes the name of a JSON file to write to
	 * @param salableProduct takes a SalableProduct to write its attributes to the file
	 * @param append if true, the properties are written to the end of the file as opposed to the start
	 */
	protected static void saveToFile(String fileName, SalableProduct[] salableProduct, boolean append) throws JSONException
	{
		PrintWriter pw = null;
		
		try
		{
			File file = new File(fileName);
			FileWriter fw = new FileWriter(file, append);
			pw = new PrintWriter(fw);
			
			ObjectMapper objectMapper = new ObjectMapper();
			String json = objectMapper.writeValueAsString(salableProduct);
			
			pw.println(json);
			
			
		} 
		catch (IOException e)
		{
			e.printStackTrace();
			throw new JSONException(e, "An error occured trying to write to the file");
			
		}
		finally
		{
			pw.close();
		}
	}

	/**
	 * This method reads the properties of a SalableProduct from a JSON output file
	 * @param fileName acccepts the name of the JSON file being read
	 * @return returns a list of SalableProducts for the inventory to use
	 */
	protected static List<SalableProduct> readFromFile(String fileName) throws JSONException
	{
		List<SalableProduct> inventory = null;
		
		try
		{
			ObjectMapper objectMapper = new ObjectMapper();
			// maps the array from the JSON file to a variable inventory of type List<SalableProduct>
			inventory = Arrays.asList(objectMapper.readValue(new File(fileName), SalableProduct[].class));
			// populates the list with all of the SalableProducts from "out.json"
			
		}
		catch(IOException e)
		{
			e.printStackTrace();
			throw new JSONException(e, "An error occured reading the file");
			
		}
		
		// returns the list of SalableProducts
		return inventory;
		
	}
	
}

