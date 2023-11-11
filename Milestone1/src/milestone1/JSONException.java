package milestone1;

public class JSONException extends Exception
{

	private static final long serialVersionUID = 1L;

	public JSONException(String msg)
	{
		super(msg);
	}
	
	public JSONException(Throwable e, String msg)
	{
		super(msg, e);
	}
}
