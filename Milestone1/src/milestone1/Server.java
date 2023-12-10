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


public class Server
{
	
	private ServerSocket serverSocket;
	private Socket clientSocket;
	private PrintWriter out;
	private BufferedReader in;

	public void start(int port) throws IOException, JSONException
	{
		try
		{
			System.out.println("Waiting for a Client connection...");
			serverSocket = new ServerSocket(port);
			clientSocket = serverSocket.accept();
			
			System.out.println("Received a Client connection on port " + clientSocket.getLocalPort());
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
				else if("R".equals(inputLine))
				{
					out.println(StoreService.readArrayToString("out.json"));
				}
				else if(inputLine.contains("{"))
				{	
					Scanner scn = new Scanner(new File("out.json"));
					String oldLine = scn.nextLine();
					oldLine = oldLine.substring(0, oldLine.length() - 1);
					
					PrintWriter pw = new PrintWriter("out.json");
					
					pw.print(oldLine + "," + inputLine + "]");
					pw.close();
					scn.close();
					
					out.println("OK");
				}
				else
				{
					// echoes an acknowledgment back to user of the server that the line was processed correctly
					System.out.println("Got a message of: " + inputLine);
					out.println("OK");
				}
			}
			// Exit message that Server is shutting down
			System.out.println("Server is shutting down");
			
			in.close();
			out.close();
			clientSocket.close();
			serverSocket.close();
		
		}
		catch (IOException e)
		{
			e.printStackTrace();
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
