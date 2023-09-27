package salables;

/**
 * 
 * the SalableProduct class is a parent class contained within the shopping cart class and represents
 * products for the user to purchase through the InventoryManager class
 *
 */
public abstract class SalableProduct implements Cloneable
{
	
	private String name;
	private String description;
	private double price;
	private int quantity;
	private int identifier;
	
	static int total = 0;	// counter that tracks every SalableProduct object created
	
	
	/**
	 * non-default SalableProduct constructor, used by inherited classes Weapon, Armor, and Health
	 * @param name	defines name member variable
	 * @param description defines description member variable
	 * @param price defines price member variable
	 */
	public SalableProduct(String name, String description, double price)
	{
		super();	
		this.name = name;
		this.description = description;
		this.price = price;
		this.quantity = 1;
		setIdentifier();	// gives the new object created a unique identifier

	}
	
	/**
	 * this method is called when a new SalableProduct object is created, giving it a unique identifier by incrementing a static total integer
	 */
	public void setIdentifier()
	{
		total++;	// static integer to keep track of existing salable products
		this.identifier = total;
	}
	
	
	/**
	 * tries to clone object it is used on and return a cloned version to prevent
	 * object address mix-up and editing of objects still in inventory
	 */
	public Object clone()
	{
		try
		{
			return super.clone();
		}
		catch(CloneNotSupportedException e)
		{
			return null;
		}
	}
	
	public abstract void showSalable(SalableProduct salable);
	
	public String getName() {
		return this.name;
	}
	public String getDescription() {
		return this.description;
	}
	public double getPrice() {
		return this.price;
	}
	public int getQuantity() {
		return this.quantity;
	}
	public int getIdentifier()
	{
		return this.identifier;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

}
