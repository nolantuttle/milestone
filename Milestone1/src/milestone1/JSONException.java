package milestone1;

/**
 * A custom exception class used to maintain encapsulation (temporary name) and handle exceptions at the StoreFront level
 */
public class JSONException extends Exception
{

	private static final long serialVersionUID = 1L;

	/**
	 * non-default exception constructor
	 * @param msg takes only an exception message to create a new Exception
	 */
	public JSONException(String msg)
	{
		super(msg);
	}
	
	/**
	 * non-default exception constructor
	 * @param e creates a new exception of type JSONException using another exception e
	 * @param msg takes an exception message to use in the Exception class constructor
	 */
	public JSONException(Throwable e, String msg)
	{
		super(msg, e);
	}
}
