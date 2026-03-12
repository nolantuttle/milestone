package salables;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.lang.Integer;

/**
 * 
 * the SalableProduct class is a parent class contained within the shopping cart class and represents
 * products for the user to purchase through the InventoryManager class
 *
 */
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonTypeInfo(use = JsonTypeInfo.Id.CLASS)
@JsonSubTypes({
    @JsonSubTypes.Type(value = Weapon.class, name = "Weapon"),

    @JsonSubTypes.Type(value = Armor.class, name = "Armor"),
    
    @JsonSubTypes.Type(value = Health.class, name = "Health")}
)	
public abstract class SalableProduct implements Cloneable, Comparable<SalableProduct>
{
	
	protected String name;
	protected String description;
	protected double price;
	protected int quantity;
	protected int identifier;
	
	static int total = 0;	// counter that tracks every SalableProduct object created
	
	
	/**
	 * non-default SalableProduct constructor, used by inherited classes Weapon, Armor, and Health
	 * @param name	defines name member variable
	 * @param description defines description member variable
	 * @param price defines price member variable
	 * @param quantity defines quantity member variable
	 */
	public SalableProduct(String name, String description, double price, int quantity)
	{
		super();	
		this.name = name;
		this.description = description;
		this.price = price;
		this.quantity = quantity;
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
	
	/**
	 * displays a salableProducts attributes, which are different for the sub-classes which is why this is abstract
	 */
	public abstract void showSalable();
	
	/**
	 * @return returns the member variable name
	 */
	public String getName() {
		return this.name;
	}
	/**
	 * @return returns the member variable description
	 */
	public String getDescription() {
		return this.description;
	}
	/**
	 * @return returns the member variable price
	 */
	public double getPrice() {
		return this.price;
	}
	/**
	 * @return returns the member variable quantity
	 */
	public int getQuantity() {
		return this.quantity;
	}
	/**
	 * @return returns the member variable identifier
	 */
	public int getIdentifier()
	{
		return this.identifier;
	}
	/**
	 * @param name uses the parameter given to update the name member variable
	 */
	public void setName(String name) {
		this.name = name;
	}
	/**
	 * @param description uses the parameter given to update the description member variable
	 */
	public void setDescription(String description) {
		this.description = description;
	}
	/**
	 * @param price uses the parameter given to update the price member variable
	 */
	public void setPrice(double price) {
		this.price = price;
	}
	/**
	 * @param quantity uses the parameter given to update the quantity member variable
	 */
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	/**
	 * compares two SalableProducts by their name and then price
	 * used to sort the products
	 */
	@Override
	public int compareTo(SalableProduct o)
	{
		int value = this.name.compareToIgnoreCase(o.name);
		if(value == 0)
		{
			return Integer.compare((int)this.price, (int)o.price);
		}
		return value;
	}

}
