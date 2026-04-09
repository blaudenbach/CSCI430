//Program for Homework 1 part c
//Name: Brandon Laudenbach
//Course: CSCI 430 Section 55
//Due Date: September 2, 2022

import java.io.*;
import java.util.LinkedList;

//Main class
class MyMain
{
	//Main method
	public static void main(String[] args)
	{
		//Beginning message
		System.out.println("This program utilizes a PersonList class to manage the data of certain people.");
		
		//Instantiate a new PersonList object
		PersonList pList = new PersonList();
		
		//Create a file object from our data file
		File file = new File("./people.txt");
		
		//Create output stream
		OutputStream oStream = System.out;
		
		//Instantiate new file object containing the people data and create input stream
		try
		{
			//Create input stream which reads from the file
			InputStream iStream = new FileInputStream(file);
			
			//Call store method to store the person objects into the linked list
			try
			{
				pList.store(iStream);
			}
			catch(IOException ioX)
			{
				ioX.printStackTrace();
			}

			System.out.println("Objects have been stored into the PersonList.\n");
		}
		catch(FileNotFoundException ex)
		{
			ex.printStackTrace();
		}

		//Call display method to display the objects in the list
		pList.display(oStream);
		
		//Testing of the find method
		System.out.println("Using the find method returns the index of a person with a given id number, or -1  if it does not exist.");
		System.out.println("Person with id 123456 has index: " + String.valueOf(pList.find("123456")));
		System.out.println("Person with id 798423 has index: " + String.valueOf(pList.find("798423")));
		System.out.println("Person with id 563748 has index: " + String.valueOf(pList.find("563748")));
		System.out.println("Person with id 876532 has index: " + String.valueOf(pList.find("876532")));
		System.out.println("Person with id 634623 has index: " + String.valueOf(pList.find("634623")));
	}
}

//Person class
class Person
{
	//Data members
	String firstName;
	String lastName;
	String id;
	
	//Constructor
	public Person(String fName, String lName, String idN)
	{
		firstName = fName;
		lastName = lName;
		id = idN;
	}
	
	//First name accessor
	public String getFirstName()
	{
		return firstName;
	}
	
	//Last name accessor
	public String getLastName()
	{
		return lastName;
	}
	
	//ID accessor
	public String getID()
	{
		return id;
	}
	
	//ToString function
	public String toString()
	{
		return firstName + " " + lastName + " " + id;
	}
}

//PersonList class
class PersonList extends LinkedList<Person>
{
	//Constructor
	public PersonList()
	{
	}
	
	//Function to store data from a file into the list
	public void store(InputStream input) throws IOException
	{
		//String to store data from the input stream
		String line = "";
		
		//Used to get data from file and convert it to char
		int i;
		char c;
		
		//Read each character in the file and create Person object from the data
		while((i = input.read()) != -1)
		{			
			c = (char)i;
			
			if(c != '\n')
			{
				line += c + "";
			}
			else
			{
				//Split line of input by spaces into an array
				String[] dataArray = line.split(" ");
				
				//Construct new person object using the data from the array
				Person newPerson = new Person(dataArray[0], dataArray[1], dataArray[2]);
				
				//Add the new person object into the linked list
				super.add(newPerson);
				
				line = "";
			}
		}
		
		//Add last person to linked listSize
		//Split line of input by spaces into an array
		String[] dataArray = line.split(" ");
		
		//Construct new person object using the data from the array
		Person newPerson = new Person(dataArray[0], dataArray[1], dataArray[2]);
		
		//Add the new person object into the linked list
		super.add(newPerson);
		
		line = "";
	}
	
	//Function to display every object stored in the list to the screen
	public void display(OutputStream output)
	{
		//Create a PrintStream object for the output
		PrintStream ps = new PrintStream(output);

		ps.println("People stored in the PersonList:");
		
		//Iterate through the list and display each element
		for(int i = 0; i < super.size(); i++)
		{
			Person p = super.get(i);
			String pString = p.toString();
			ps.println(pString);
		}
		
		ps.println("");
	}
	
	//Function to find a person object with the specified id number and return its index
	public int find(String sid)
	{	
		//Iterate through the linked list to search for the given id number
		for(int i = 0; i < super.size(); i++)
		{
			Person p = super.get(i);
			
			//Check if the ID numbers are equal
			if(sid.equals(p.getID()))
			{
				return i;
			}
		}
		
		return -1;
	}
	
}