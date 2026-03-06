package com.bridgelabz;
import java.util.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

import com.bridgelabz.model.*;

public class AddressBookMain {
	
	private static List<Contacts> contacts = new ArrayList<>();
	
	public static void add(String str) {
		String[] data = str.split(":");
		if(data.length != 8) {
			throw new IllegalArgumentException("Invalid/Incomplete Input");
		}
		
		contacts.add(new Contacts(data[0], data[1], data[2], data[3], data[4], 
				Integer.parseInt(data[5]), data[6], data[7]));
	}

	public static void main(String[] args) throws IOException {
			
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		String line;
		while((line = br.readLine()) != null) {
			add(line);
		}
		
		for(Contacts c: contacts) {
			System.out.println(c.toString());
		}
	}
}
