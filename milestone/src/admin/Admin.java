package admin;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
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
	 */
	public void start(String string, int port)
	{
		try
		{
			// connects to the remote server on specified address and port
			clientSocket = new Socket(string, port);
			
			out = new PrintWriter(clientSocket.getOutputStream(), true);
			in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
		} 
		catch (UnknownHostException e)
		{
			System.out.println("The IP being connected to is unreachable/incorrect.");	// error message
			System.exit(0);	// kills the program
		} 
		catch (IOException e)
		{
			System.out.println("Something went wrong sending/receiving messages with the server.");	// error message
		}
	}
	
	/**
	 * @param msg takes a string parameter to send to the server
	 * @return returns the next line read from the BufferedReader
	 */
	public String sendMessage(String msg)
 	{ 
		try
		{
			// sends a message to server with terminating line feed
			out.println(msg);
			
			// returns the response from the server
			return in.readLine();
		} 
		catch (IOException e)
		{
			System.out.println("Something went wrong sending a message to the server.");	// error message
			return "Bad message, try again.";
		}
	}
	
	/**
	 * closes up the print writer and buffered reader as well as the two sockets
	 */
	public void cleanup()
	{
		try
		{
			// close all input and output network buffers/sockets
			in.close();
			out.close();
			clientSocket.close();
		} 
		catch (IOException e)
		{
			System.out.println("Could not close all sockets/writers/readers. ");	// error message
		}
	}

	/**
	 * @param args main method arguments
	 */
	public static void main(String[] args)
	{
		Admin client = new Admin();
		client.start("127.0.0.1", 6666);	// initializes a client socket
		
		String message = "";	// this string holds the message to send to the server socket
		String response = "";	// this string holds the response from the server
		Scanner scn = new Scanner(System.in);
		
		System.out.println("-----------------------------");
		System.out.println("Welcome to Nolan's Admin Application!");	// Welcome message
		System.out.println("-----------------------------");
		
		while(message != "Q")	// quits the client input loop when the client types in Q for quit
		{
			// this PrintWriter edits the message.json file which holds temporary data either to or from server
			PrintWriter pw;
			try
			{	// this edits the temporary file
				pw = new PrintWriter(new File("message.json"));
				Thread.sleep(1000);	// waits 1 second to give some slack for the other application
			
			
			// menu stuff
			System.out.println("Commands:");
			System.out.println("<R> Displays the store's entire inventory");
			System.out.println("<U> Creates and updates the store's inventory with a new product");	
			System.out.println("<Q> Quits the application");
			
			message = scn.nextLine();	// user's command input
			
				// the "R" command logic
				if(message.equalsIgnoreCase("R"))
				{
					pw.write(""); // clears out message.json
					response = client.sendMessage(message);
					pw.append(response);	// takes the server's reponse and writes it to a message.json file
					pw.close();
					System.out.println("Here is the store's current inventory: ");
					for (int i = 0; i < StoreService.readFromFile("message.json").size(); i++)	
					{
						StoreService.readFromFile("message.json").get(i).showSalable();	
						// interprets the message written to that json file using the StoreService class from the store application
					}
				}
				// the "U" command logic for updating inventory with a new salable
				else if(message.equalsIgnoreCase("U"))
				{
					// clears out message.json
					pw.write("");
					pw.close();
					
					// sets a temporary string to hold all the parameters needed to construct a salable
					String tempString = "";
					System.out.println("Creating a Salable Product... ");
					System.out.println("Type (Weapon/Armor/Health): ");		// token 0
					tempString += scn.nextLine() + "|";
					System.out.println("Name: ");	// token 1
					tempString += scn.nextLine() + "|";
					System.out.println("Description: ");	// token 2
					tempString += scn.nextLine() + "|";
					System.out.println("Price: ");		// token 3
					tempString += scn.nextLine() + "|";
					System.out.println("Quantity: ");		// token 4
					tempString += scn.nextLine() + "|";
					
					// splits up the temporary string into tokens and uses the tokens to initialize a salable
					
					if(tempString.contains("Weapon"))
					{
						System.out.println("Damage: ");
						tempString += scn.nextLine() + "|";
						
						String tokens[] = tempString.split("\\|"); // splits up the U input into its individual parameters to construct a salable
						Weapon tempSalable = new Weapon(tokens[1], tokens[2], Double.valueOf(tokens[3]), Integer.valueOf(tokens[4]), Integer.valueOf(tokens[5]));
						StoreService.saveToFile("message.json", tempSalable, true);	// converts recently made salable into JSON and puts it in .json file
						tempSalable.showSalable();	// displays the newly made salable to user
					}
					else if(tempString.contains("Armor"))
					{
						System.out.println("Durability: ");
						tempString += scn.nextLine() + "|";
						
						String tokens[] = tempString.split("\\|"); // splits up the U input into its individual parameters to construct a salable
						Armor tempSalable = new Armor(tokens[1], tokens[2], Double.valueOf(tokens[3]), Integer.valueOf(tokens[4]), Integer.valueOf(tokens[5]));
						StoreService.saveToFile("message.json", tempSalable, true);	// converts recently made salable into JSON and puts it in .json file
						tempSalable.showSalable();	// displays the newly made salable to user
					}
					else if(tempString.contains("Health"))
					{
						System.out.println("Health: ");
						tempString += scn.nextLine() + "|";
						
						String tokens[] = tempString.split("\\|"); // splits up the U input into its individual parameters to construct a salable
						Health tempSalable = new Health(tokens[1], tokens[2], Double.valueOf(tokens[3]), Integer.valueOf(tokens[4]), Integer.valueOf(tokens[5]));
						StoreService.saveToFile("message.json", tempSalable, true);	// converts recently made salable into JSON and puts it in .json file
						tempSalable.showSalable();	// displays the newly made salable to user
					}
					
						response = client.sendMessage(StoreService.readToString("message.json"));
					}
					else if(!message.equalsIgnoreCase("Q"))	// runs when input isnt "R", "U", or "Q"
					{
						System.out.println("Bad input, try again.");
					}
					else
					{
						System.exit(0);
					}
			} 
			catch (FileNotFoundException e)
			{
				System.out.println("File name/directory is incorrect.");	// error message
			} 
			catch (InterruptedException e)
			{
				System.out.println("The Admin application was interrupted by something.");	// error message
			}
			catch (JSONException e)
			{
				System.out.println("The Admin application could not interpret the server's messages..");	// error message
			}
		}
		
		scn.close();	
		// closing PrintWriters, sockets, etc.
		client.cleanup();
	}
}
