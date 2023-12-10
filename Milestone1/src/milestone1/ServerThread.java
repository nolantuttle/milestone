package milestone1;


import java.io.IOException;

public class ServerThread extends Thread
{

	@Override
	public void run()
	{
		// creates an instance of a server
		Server server = new Server();
		try
		{
			// starts the server on port 6666 which waits until shutdown command is received to return
			server.start(6666);
			// cleans up input/output network buffers/sockets
			server.cleanup();
		}
		catch(IOException e)
		{
			e.printStackTrace();
		} catch (JSONException e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
