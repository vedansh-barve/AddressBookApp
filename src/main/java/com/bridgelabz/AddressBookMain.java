package com.bridgelabz;
import java.util.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

import com.bridgelabz.model.*;

public class AddressBookMain {
	
	private static List<Contacts> contacts = new ArrayList<>();
	static Scanner input = new Scanner(System.in);
	
	public static void add(String str) {
		String[] data = str.split(":");
		if(data.length != 8) {
			throw new IllegalArgumentException("Invalid/Incomplete Input");
		}
		
		Contacts con = new Contacts(data[0], data[1], data[2], data[3], data[4], 
				Integer.parseInt(data[5]), data[6], data[7]);
		
		for(Contacts c: contacts) {
			if(c.equals(con)) {
				System.out.println("Person already exists: " + c.getFirstName() + " " + c.getLastName());
				return;
			}
		}
		
		contacts.add(con);
	}
	
	public static void update(String name, String str) {
		String[] data = str.split(":");
		if(data.length != 8) {
			throw new IllegalArgumentException("Invalid/Incomplete Input");
		}
		
		for(Contacts c: contacts) {
			if((name).equalsIgnoreCase(c.getFirstName() + " " + c.getLastName())){
				c.setFirstName(data[0]);
				c.setLastName(data[1]);
				c.setAddress(data[2]);
				c.setCity(data[3]);
				c.setState(data[4]);
				c.setZip(Integer.parseInt(data[5]));
				c.setPhoneNo(data[6]);
				c.setEmail(data[7]);
				
				return;
			}
		}
		System.out.println("User not found");
	}
	
	public static void delete(String name) {
		
		Iterator<Contacts> it = contacts.iterator();
		while(it.hasNext()) {
			Contacts c = it.next();
			
			if(name.equalsIgnoreCase(c.getFirstName() + " " + c.getLastName())) {
				it.remove();
				return;
			}
		}
		System.out.println("User not found");
	}
	
	public static List<Contacts> searchByCity(String city){
		return contacts.stream().filter(c -> c.getCity().equalsIgnoreCase(city)).toList();
	}
	
	public static List<Contacts> searchByState(String state){
		return contacts.stream().filter(c -> c.getState().equalsIgnoreCase(state)).toList();
	}

	public static void main(String[] args) throws IOException {
		
		System.out.println("---------------Welcome to Address Book App------------------");
		System.out.println();
		
		System.out.println("Enter the number of contacts you want to add: ");
		int n = input.nextInt();
		
		while(n != 0) {
			System.out.println("Enter firstName:LastName:Address:city:state:zip:phoneNo:email");
			String str = input.next();
			
			add(str);
		}
		
		for(Contacts c: contacts) {
			System.out.println(c.toString());
		}
		
		update("ritesh thakre", "ritesh:thakre:piplani:bhopal:MP:462022:6778899089:ritesh@gmail.com");
		System.out.println();
		for(Contacts c: contacts) {
			System.out.println(c.toString());
		}
		
		System.out.println();
		delete("ashish singh");
		for(Contacts c: contacts) {
			System.out.println(c.toString());
		}
		
		
		System.out.println();
		System.out.println("Filter Contacts by city: " + searchByCity("bhopal").toString());
		System.out.println("Filter Contacts by state: " + searchByState("MP").toString());
		
		
	}
}
