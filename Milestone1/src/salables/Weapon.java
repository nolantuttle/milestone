package salables;

public class Weapon extends SalableProduct {
	
	/**
	 * 
	 * @param name is used to call the non-default SalableProduct constructor
	 * @param description is used to call the non-default SalableProduct constructor
	 * @param price is used to call the non-default SalableProduct constructor
	 */
	public Weapon(String name, String description, double price)
	{
		super(name, description, price);
	}

}
