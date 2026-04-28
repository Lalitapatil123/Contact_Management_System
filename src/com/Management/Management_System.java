package com.Management;

import java.io.File;
import java.io.FileWriter;
import java.util.*;

public class Management_System {
	
	 static HashMap<String,String>contacts =new HashMap<>();
	static final String FILE_NAME= "contact.txt";
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String args[]) {
		
		loadData();
		int choice;
		do {
			System.out.println("\n=== Contact Manager===");
			System.out.println("1.Add Contact");
			System.out.println("2.Delte Contact");
			System.out.println("3.Search Contact");
			System.out.println("4.DIspaly All Contacts");
			System.out.println("5.save and Exit");
			
			System.out.println("Enter choice:");
			choice = sc.nextInt();
			sc.nextLine();
			
			
			switch(choice) {
			case 1:addContact();
			break;
			case 2:deleteContact();
			break;
			case 3:searchContact();
			break;
			case 4:displayContact();
			break;
			case 5:saveContact();
			System.out.println("saved successfully!");
			default:
				System.out.println("Invalid choice");
			}
		}while(choice!=5);
		
	}

            static void loadData() {
            	try {
            	File file=new File(FILE_NAME);
            	if(!file.exists())return;
            	
            	Scanner sc=new Scanner(file);
            	while(sc.hasNextLine()) {
            		String line=sc.nextLine();
            		String data[]=line.split(",");
            		
            		contacts.put(data[0],data[1]);
            	}
            sc.close();
            
            	
            	}catch(Exception e) {
            		System.out.println("Error loading file");
            		
            	}


		
	}

			static void saveContact() {
		try {
			FileWriter fw=new FileWriter(FILE_NAME);
			
			for(String name:contacts.keySet()) {
				fw.write(name+","+contacts.get(name)+"\n");
			}
			fw.close();
			
			
		}catch(Exception e) {
			System.out.println("Error saving file!");
		}
		
	}

			 static void displayContact() {
		if(contacts.isEmpty()) {
			System.out.println("No Contact Available!");
			return;
		}
		for(String name:contacts.keySet()) {
			System.out.println(name +":"+contacts.get(name));
			
		}
		
	}

			static void searchContact() {
            System.out.println("Enter name to search:");
            String name=sc.nextLine();
            
            if(contacts.containsKey(name)) {
            	System.out.println("phone: " +contacts.get(name));
            }else {
            	System.out.println("Contact Not Found!");
            }

		
	}

			static void deleteContact() {
            System.out.println("Enter name to detele:");
            String name=sc.nextLine();
            
            if(contacts.containsKey(name)) {
            	contacts.remove(name);
            	System.out.println("Contact deleted!");
            	
            }else {
            	System.out.println("Contact not Found!");
            }
            	
		
		
	}

		   static void addContact() {
        	   
        	   System.out.println("Enter Name: ");
        	   String name=sc.nextLine();
        	   
        	   System.out.println("Enter Phone: ");
        	   String phone=sc.nextLine();
        	   
        	   contacts.put(name, phone);
        	   System.out.println("Contact Added!");
        	   
           }
           

}
