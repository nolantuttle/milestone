package milestone1;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.ObjectMapper;

import salables.SalableProduct;


/**
 * This class accepts a client connection over the network and acccepts String commands
 * The InventoryManager can be modified using a separate Admin application through this Server
 */
public class Server
{
	
	private ServerSocket serverSocket;
	private Socket clientSocket;
	private PrintWriter out;
	private BufferedReader in;

	/**
	 * This method starts the server on the given port so that the client (Admin) can connect
	 * @param port uses the given port to start a ServerSocket
	 */
	public void start(int port)
	{
		try
		{
			System.out.println("Accepting Client connections...");
			serverSocket = new ServerSocket(port);
			clientSocket = serverSocket.accept();
			
			System.out.println("Received a Client connection!");
			out = new PrintWriter(clientSocket.getOutputStream(), true);
			in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
			
			String inputLine;
			
			while((inputLine = in.readLine()) != null)
			{
				// if a period command then the server shuts down
				if("Q".equals(inputLine))
				{
					System.out.println("Got a message to shut the Server down");
					out.println("QUIT");
					break;
				}
				else if(inputLine.equalsIgnoreCase("R"))
				{
					System.out.println("Got a message of: " + inputLine);
					out.println(StoreService.readArrayToString("out.json"));
				}
				else
				{	
					Scanner scn = new Scanner(new File("out.json"));
					String oldLine = scn.nextLine();
					scn.close();
					
					oldLine = StoreService.readArrayToString("out.json");
					oldLine = oldLine.substring(0, oldLine.length() - 1);
					oldLine = oldLine + "," + inputLine + "]";
					PrintWriter pw = new PrintWriter(new File("out.json"));
					pw.append(oldLine);
					pw.close();
					
					out.println("OK");
					System.out.println("-----------------------------");
					System.out.println("A new product has been added to inventory!");
					System.out.println("Restart the store application to update!");
					System.out.println("-----------------------------");
				}
			}
			// Exit message that Server is shutting down
			System.out.println("Server is shutting down");
			
			cleanup();
		
		}
		catch (IOException e)
		{
			System.out.println("Something went wrong with the server thread");
		}
	}
	
	/**
	 * closes up the print writer and buffered reader as well as the two sockets
	 * @throws IOException unhandled exception for demonstration purposes
	 */
	public void cleanup() throws IOException
	{
		// close all input/output network buffers and sockets
		in.close();
		out.close();
		clientSocket.close();
		serverSocket.close();
	}
	
}
