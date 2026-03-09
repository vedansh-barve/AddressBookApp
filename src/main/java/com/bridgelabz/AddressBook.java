package com.bridgelabz;

import java.util.*;
import java.util.stream.*;
import java.io.FileOutputStream;
import java.io.IOException;

import com.bridgelabz.model.*;

public class AddressBook {
	
	private String addressBookName;
	private List<Contacts> contacts = new ArrayList<>();
	private Map<String, Contacts> mapByName = new HashMap<>();
	private Map<String, List<Contacts>> mapByCity = new HashMap<>();
	private Map<String, List<Contacts>> mapByState = new HashMap<>();
	
	public AddressBook(String addressBookName) {
		this.addressBookName = addressBookName;
	}
	
	public String getAddressName() {
		return addressBookName;
	}
	
	public void setAddressBookName(String name) {
		this.addressBookName = name;
	}
	
	public List<Contacts> getContacts(){
		return contacts;
	}
	
	public Map<String, Contacts> getMapByName(){
		return mapByName;
	}
	
	public Map<String, List<Contacts>> getMapByCity(){
		return mapByCity;
	}
	
	public Map<String, List<Contacts>> getMapByState(){
		return mapByState;
	}
	
	public void add(String str) {
		String[] data = str.split(":");
		if(data.length != 8) {
			throw new IllegalArgumentException("Invalid/Incomplete Input");
		}
		
		Contacts con = new Contacts(data[0], data[1], data[2], data[3], data[4], 
				Integer.parseInt(data[5]), data[6], data[7]);
		
		String key = (con.getFirstName() + " " + con.getLastName()).toLowerCase();
		if(mapByName.containsKey(key)) {
			System.out.println("Name Already exits : " + key);
			return;
		}
		
		contacts.add(con);
		
		mapByName.put(key, con);
		
		// storing mapByCity
		key = con.getCity().toLowerCase();
		if(mapByCity.containsKey(key)) {
			List<Contacts> city = mapByCity.get(key);
			city.add(con);
			mapByCity.put(key, city);
		}
		else {
			List<Contacts> city = new ArrayList<>();
			city.add(con);
			mapByCity.put(key, city);
		}
		
		// storing mapByState
		key = con.getState().toLowerCase();
		if(mapByState.containsKey(key)) {
			List<Contacts> state = mapByState.get(key);
			state.add(con);
			mapByState.put(key, state);
		}
		else {
			List<Contacts> state = new ArrayList<>();
			state.add(con);
			mapByState.put(key, state);
		}
	}
	
	public void update(String name, String str) {
		String[] data = str.split(":");
		if(data.length != 8) {
			throw new IllegalArgumentException("Invalid/Incomplete Input");
		}
		
		Contacts con = new Contacts(data[0], data[1],data[2],data[3],data[4],Integer.parseInt(data[5]),data[6],data[7]);
		
		for(Contacts c: contacts) {
			if((name).equalsIgnoreCase(c.getFirstName() + " " + c.getLastName())){
				
				mapByName.remove(c.getFirstName() + " " + c.getLastName());
				mapByName.put(con.getFirstName() + " " + con.getLastName(), con);
				
				String key = c.getCity().toLowerCase();
				List<Contacts> city1 = mapByCity.get(key);
				city1.remove(c);
				mapByCity.put(key, city1);
				
				key = c.getState().toLowerCase();
				List<Contacts> state1 = mapByState.get(key);
				state1.remove(c);
				mapByState.put(key, state1);
				
				key = con.getCity().toLowerCase();
				if(mapByCity.containsKey(key)) {
					List<Contacts> city = mapByCity.get(key);
					city.add(con);
					mapByCity.put(key, city);
				}
				else {
					List<Contacts> city = new ArrayList<>();
					city.add(con);
					mapByCity.put(key, city);
				}
				
				key = con.getState().toLowerCase();
				if(mapByState.containsKey(key)) {
					List<Contacts> state = mapByState.get(key);
					state.add(con);
					mapByState.put(key, state);
				}
				else {
					List<Contacts> state = new ArrayList<>();
					state.add(con);
					mapByState.put(key, state);
				}
				c.setAddress(con.getAddress());
   			 	c.setCity(con.getCity());
   			 	c.setEmail(con.getEmail());
   			 	c.setFirstName(con.getFirstName());
   			 	c.setLastName(con.getLastName());
   			 	c.setPhoneNo(con.getPhoneNo());
   			 	c.setState(con.getState());
   			 	c.setZip(con.getZip());
				
				return;
			}
		}
		System.out.println("User not found");
	}  
	
	public void delete(String name) {
		
		Iterator<Contacts> it = contacts.iterator();
		while(it.hasNext()) {
			Contacts c = it.next();
			
			String key = (c.getFirstName() + " " + c.getLastName()).toLowerCase();
			
			if(name.equalsIgnoreCase(key)) {
				System.out.println("Deleted account: " + c.toString());
				
				mapByName.remove(key);
				
				key = c.getCity().toLowerCase();
				List<Contacts> city = mapByCity.get(key);
				city.remove(c);
				mapByCity.put(key,city);
	              
				key = c.getState().toLowerCase();
				List<Contacts> state = mapByState.get(key);
				state.remove(c);
				mapByState.put(key, state);
				
				it.remove();
				return;
			}
		}
		System.out.println("User not found");
	}
	
	public List<Contacts> searchByCity(String city){
    	city = city.toLowerCase();
    	return mapByCity.get(city);
    }
    
    public List<Contacts> searchByState(String state){
    	state = state.toLowerCase();
    	return mapByState.get(state);
    }
    
    public Map<String,Integer> countByCity(){
    	return mapByCity.entrySet().stream().collect(Collectors.toMap(a->a.getKey(),a->a.getValue().size()));
    }
	   
    public Map<String,Integer> countByState(){
    	return mapByState.entrySet().stream().collect(Collectors.toMap(a->a.getKey(),a->a.getValue().size()));
    }
    
    public List<Contacts> sortByName() {
    	return contacts.stream().sorted(Comparator.comparing(Contacts::getFirstName).thenComparing(Comparator.comparing(Contacts::getLastName))).toList();
    }
    
    public List<Contacts> sortByCity(){
    	return contacts.stream().sorted(Comparator.comparing(Contacts::getCity)).toList();
    }
	   
    public List<Contacts> sortByState(){
    	return contacts.stream().sorted(Comparator.comparing(Contacts::getState)).toList();
    }
	   
    public List<Contacts> sortByZipCode(){
    	return contacts.stream().sorted(Comparator.comparing(Contacts::getZip)).toList();
    }
    
    public void writeInfile(String s) throws IOException{
    	FileOutputStream file = new FileOutputStream(s);
    	for(Contacts c: contacts) {
    		file.write(c.toString().getBytes());
    	}
    }
}
