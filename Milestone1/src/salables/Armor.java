package salables;

/**
 * child class of SalableProduct, available for purchase in the store
 */
public class Armor extends SalableProduct{

	private int durability;
	
	/**
	 * @param name is used to call the non-default SalableProduct constructor
	 * @param description is used to call the non-default SalableProduct constructor
	 * @param price is used to call the non-default SalableProduct constructor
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
	public void showSalable(SalableProduct salable) {
		System.out.println("---------------------");
		System.out.println("ITEM ID: #" + (salable.getIdentifier()));
		System.out.println("---------------------");
		
		System.out.println("Item Name: " + salable.getName());
		System.out.println("Description: " + salable.getDescription());
		System.out.println("Durability: " + getDurability());
		System.out.println("Quantity: " + salable.getQuantity());
		System.out.println("Price: $" + salable.getPrice());
		
	}

	/**
	 * @return returns the member variable durability
	 */
	public int getDurability() {
		return durability;
	}
	
}
