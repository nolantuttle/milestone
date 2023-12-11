package milestone1;


import java.io.IOException;

/**
 * This thread runs the Server class and ensures it can run independently of the StoreFront application
 */
public class ServerThread extends Thread
{

	@Override
	/**
	 * Overridden run method for a custom thread with a set port and automatic socket/IO cleanup
	 */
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
			System.out.println("Something went wrong trying to start the Server.");	// error message
			System.exit(0);	// kills the program
		} 
	}
	
}
