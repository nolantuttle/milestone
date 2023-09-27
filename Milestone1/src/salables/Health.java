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
	 */
	public Health(String name, String description, double price)
	{
		super(name, description, price);
	}
	
	public void showSalable(SalableProduct salable) {
		System.out.println("ID: " + salable.getIdentifier());
		System.out.println("Item Name: " + salable.getName());
		System.out.println("Description: " + salable.getDescription());
		System.out.println("Damage: " + getHp());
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
