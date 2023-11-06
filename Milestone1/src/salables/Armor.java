package salables;

/**
 * child class of SalableProduct, available for purchase in the store
 */
public class Armor extends SalableProduct{

	private int durability;
	
	/**
	 * default constructor, empty strings and 0 for values
	 */
	public Armor()
	{
		super("", "", 0, 0);
		durability = 0;
	}
	
	/**
	 * @param name is used to call the non-default SalableProduct constructor
	 * @param description is used to call the non-default SalableProduct constructor
	 * @param price is used to call the non-default SalableProduct constructor
	 * @param quantity is used to call the non-default SalableProduct constructor
	 * @param durability is used to set the member variable of Armor
	 */
	public Armor(String name, String description, double price, int quantity, int durability)
	{
		super(name, description, price, quantity);
		this.durability = durability;
	}
	
	/**
	 * abstracted method from SalableProduct to display all member variables in a menu
	 */
	public void showSalable() {
			System.out.println("---------------------");
			System.out.println("ITEM ID: #" + (getIdentifier()));
			System.out.println("---------------------");
			
			System.out.println("Item Name: " + getName());
			System.out.println("Description: " + getDescription());
			System.out.println("Durability: " + getDurability());
			System.out.println("Quantity: " + getQuantity());
			System.out.println("Price: $" + getPrice());
		
	}

	/**
	 * @return returns the member variable durability
	 */
	public int getDurability() {
		return durability;
	}
	
}
