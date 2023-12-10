package admin;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.List;
import java.util.Scanner;

import milestone1.JSONException;
import milestone1.StoreService;
import salables.Armor;
import salables.Health;
import salables.SalableProduct;
import salables.Weapon;

/**
 * This class is a client made to communicate with the Server class
 */
public class Admin
{
	
	private Socket clientSocket;
	private PrintWriter out;
	private BufferedReader in;
	
	/**
	 * This method creates a new client socket object and initializes the reader/writers needed to communicate with server socket
	 * @param string takes a host name for the socket being made
	 * @param port takes the port number to use for the client to connect with
	 * @throws IOException unhandled exception for demonstration purposes
	 */
	public void start(String string, int port) throws UnknownHostException, IOException
	{
		// connects to the remote server on specified address and port
		clientSocket = new Socket(string, port);
		
		out = new PrintWriter(clientSocket.getOutputStream(), false);
		in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
	
		
	}
	
	/**
	 * @param msg takes a string parameter to send to the server
	 * @return returns the next line read from the BufferedReader
	 * @throws IOException unhandled exception for demonstration purposes
	 */
	public String sendMessage(String msg) throws IOException
 	{ 
		// sends a message to server with terminating line feed
		out.println(msg);
		
		// returns the response from the server
		return in.readLine();
	}
	
	/**
	 * closes up the print writer and buffered reader as well as the two sockets
	 * @throws IOException unhandled exception for demonstration purposes
	 */
	public void cleanup() throws IOException
	{
		// close all input and output network buffers/sockets
		in.close();
		out.close();
		clientSocket.close();
	}

	/**
	 * @param args main method arguments
	 * @throws IOException unhandled exception for demonstration purposes
	 * @throws InterruptedException unhandled exception for demonstration purposes
	 */
	public static void main(String[] args) throws IOException, InterruptedException, JSONException
	{
		Admin client = new Admin();
		client.start("127.0.0.1", 6666);
		
		String message = "";
		String response = "";
		Scanner scn = new Scanner(System.in);
		
		// this PrintWriter and file hold temporary JSON info retrieved from the store using the 'R' command
		FileWriter fw = new FileWriter(new File("message.json"), false);
		
		while(message != "Q")
		{
			System.out.println("Type a command");
			message = scn.nextLine();
			
			if(message.contains("R"))
			{
				response = client.sendMessage(message);
				fw.append(response);
				fw.close();
				System.out.println("Here is the store's current inventory: ");
				for (int i = 0; i < StoreService.readFromFile("message.json").size(); i++)
				{
					StoreService.readFromFile("message.json").get(i).showSalable();
				}
			}
			if(message.contains("U"))
			{
				
				System.out.println("Creating a Salable Product... ");
				System.out.println("Type (Weapon/Armor/Health): ");		// token 0
				message += scn.nextLine() + "|";
				System.out.println("Name: ");	// token 1
				message += scn.nextLine() + "|";
				System.out.println("Description: ");	// token 2
				message += scn.nextLine() + "|";
				System.out.println("Price: ");		// token 3
				message += scn.nextLine() + "|";
				System.out.println("Quantity: ");		// token 4
				message += scn.nextLine() + "|";
				
				if(message.contains("Weapon"))
				{
					System.out.println("Damage: ");
					message += scn.nextLine() + "|";
					
					String tokens[] = message.split("\\|"); // splits up the U input into its individual parameters to construct a salable
					Weapon tempSalable = new Weapon(tokens[1], tokens[2], Double.valueOf(tokens[3]), Integer.valueOf(tokens[4]), Integer.valueOf(tokens[5]));
					StoreService.saveToFile("message.json", tempSalable, true);	// converts recently made salable into JSON and puts it in .json file
					tempSalable.showSalable();
				}
				else if(message.contains("Armor"))
				{
					System.out.println("Durability: ");
					message += scn.nextLine() + "|";
					
					String tokens[] = message.split("\\|"); // splits up the U input into its individual parameters to construct a salable
					Armor tempSalable = new Armor(tokens[1], tokens[2], Double.valueOf(tokens[3]), Integer.valueOf(tokens[4]), Integer.valueOf(tokens[5]));
					StoreService.saveToFile("message.json", tempSalable, true);	// converts recently made salable into JSON and puts it in .json file
					tempSalable.showSalable();
				}
				else if(message.contains("Health"))
				{
					System.out.println("Health: ");
					message += scn.nextLine() + "|";
					
					String tokens[] = message.split("\\|"); // splits up the U input into its individual parameters to construct a salable
					Health tempSalable = new Health(tokens[1], tokens[2], Double.valueOf(tokens[3]), Integer.valueOf(tokens[4]), Integer.valueOf(tokens[5]));
					StoreService.saveToFile("message.json", tempSalable, true);	// converts recently made salable into JSON and puts it in .json file
					tempSalable.showSalable();
				}
				
				client.sendMessage(StoreService.readToString("message.json"));
				scn.close();
			}
		}
		
		client.cleanup();
	}
}
