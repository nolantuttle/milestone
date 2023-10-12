package salables;

/**
 * child class of SalableProduct, available for purchase in the store
 */
public class Health extends SalableProduct {
	
	private int hp;

	/**
	 * @param name is used to call the non-default SalableProduct constructor
	 * @param description is used to call the non-default SalableProduct constructor
	 * @param price is used to call the non-default SalableProduct constructor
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
	public void showSalable(SalableProduct salable) {
		System.out.println("---------------------");
		System.out.println("ITEM ID: #" + (salable.getIdentifier()));
		System.out.println("---------------------");
		
		System.out.println("Item Name: " + salable.getName());
		System.out.println("Description: " + salable.getDescription());
		System.out.println("Health: +" + getHp());
		System.out.println("Quantity: " + salable.getQuantity());
		System.out.println("Price: $" + salable.getPrice());
		
	}

	/**
	 * @return returns the member variable hp as an int
	 */
	public int getHp() {
		return hp;
	}
	
}
