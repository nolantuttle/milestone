package salables;

/**
 * child class of SalableProduct, available for purchase in the store
 */
public class Weapon extends SalableProduct {
	
	private int damage;
	
	/**
	 * default constructor, empty strings and 0 for values
	 */
	public Weapon()
	{
		super("", "", 0, 0);
		damage = 0;
	}
	
	/**
	 * @param name is used to call the non-default SalableProduct constructor
	 * @param description is used to call the non-default SalableProduct constructor
	 * @param price is used to call the non-default SalableProduct constructor
	 * @param quantity is used to call the non-default SalableProduct constructor
	 * @param damage is used to set the member variable of Weapon
	 */
	public Weapon(String name, String description, double price, int quantity, int damage)
	{
		super(name, description, price, quantity);
		this.damage = damage;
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
		System.out.println("Damage: " + getDamage());
		System.out.println("Quantity: " + getQuantity());
		System.out.println("Price: $" + getPrice());
		
	}
	
	/**
	 * @return returns the member variable damage as an int
	 */
	public int getDamage() {
		return damage;
	}

}
