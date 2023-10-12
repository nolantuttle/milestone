package salables;

/**
 * child class of SalableProduct, available for purchase in the store
 */
public class Weapon extends SalableProduct {
	
	private int damage;
	
	/**
	 * @param name is used to call the non-default SalableProduct constructor
	 * @param description is used to call the non-default SalableProduct constructor
	 * @param price is used to call the non-default SalableProduct constructor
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
	public void showSalable(SalableProduct salable) {
		System.out.println("---------------------");
		System.out.println("ITEM ID: #" + (salable.getIdentifier()));
		System.out.println("---------------------");
		
		System.out.println("Item Name: " + salable.getName());
		System.out.println("Description: " + salable.getDescription());
		System.out.println("Damage: " + getDamage());
		System.out.println("Quantity: " + salable.getQuantity());
		System.out.println("Price: $" + salable.getPrice());
		
	}
	
	/**
	 * @return returns the member variable damage as an int
	 */
	public int getDamage() {
		return damage;
	}

}
