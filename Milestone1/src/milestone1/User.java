package milestone1;

public class User {

	private double money;
	
	/**
	 * non-default constructor
	 * @param money sets the member variale of money as a double
	 */
	public User(double money)
	{
		this.money = money;
	}
	
	/**
	 * @return returns the member variable money
	 */
	public double getMoney()
	{
		return this.money;
	}
	
	/**
	 * @param money sets the member variale of money as a double
	 */
	public void setMoney(double money)
	{
		this.money = money;
	}
	
}
