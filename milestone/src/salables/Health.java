package salables;

/**
 * child class of SalableProduct, available for purchase in the store
 */
public class Health extends SalableProduct {
	
	private int hp;

	/**
	 * default constructor, empty strings and 0 for values
	 */
	public Health()
	{
		super("", "", 0, 0);
		hp = 0;
	}
	
	/**
	 * @param name is used to call the non-default SalableProduct constructor
	 * @param description is used to call the non-default SalableProduct constructor
	 * @param price is used to call the non-default SalableProduct constructor
	 * @param quantity is used to call the non-default SalableProduct constructor
	 * @param hp is used to set the member variable hp
	 */
	public Health(String name, String description, double price, int quantity, int hp)
	{
		super(name, description, price, quantity);
		this.hp = hp;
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
		System.out.println("Health: +" + getHp());
		System.out.println("Quantity: " + getQuantity());
		System.out.println("Price: $" + getPrice());
		
	}

	/**
	 * @return returns the member variable hp as an int
	 */
	public int getHp() {
		return hp;
	}
	
}
