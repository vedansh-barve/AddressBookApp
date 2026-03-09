package com.bridgelabz.database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.bridgelabz.model.*;

public class SQLOperation {
	private static Connection con;
    
    public static void add (Contacts contacts,String addressBookName) {
  	  try {
  		  con = ConnectDatabase.getConnection();
  		  String url = "Insert into contacts(first_name,last_name,address,city,state,zip,phone_no,email,addressBookType) values(?,?,?,?,?,?,?,?,?)";
  		  
  		  PreparedStatement per = con.prepareStatement(url);
  		  per.setString(1,contacts.getFirstName());
  		  per.setString(2,contacts.getLastName());
  		  per.setString(3,contacts.getAddress());
  		  per.setString(4,contacts.getCity());
  		  per.setString(5,contacts.getState());
  		  per.setInt(6,contacts.getZip());
  		  per.setString(7, contacts.getPhoneNo());
  		  per.setString(8,contacts.getEmail());
  		  per.setString(9,addressBookName);
  		  int s = per.executeUpdate();
  		  
  	  }catch(Exception e) {
  		  System.out.println(e.getMessage());
  	  }
  	 
    }
    public static List<Contacts> getAll(String s) throws SQLException {
  	  List<Contacts> list = new ArrayList<>();
  	  con = ConnectDatabase.getConnection();
  	  String url = "Select * from contacts where addressBooktype = ?";
  	  PreparedStatement st = con.prepareStatement(url);
  	  st.setString(1, s);
  	  ResultSet set = st.executeQuery();
  	  while(set.next()) {
  		  Contacts temp = new Contacts();
  		  temp.setFirstName(set.getString("first_name"));
  		  temp.setLastName(set.getString("last_name"));
  		  temp.setAddress(set.getString("address"));
  		  temp.setCity(set.getString("city"));
  		  temp.setState(set.getString("state"));
  		  temp.setZip(set.getInt("zip"));
  		  temp.setPhoneNo(set.getString("phone_no"));
  		  temp.setEmail(set.getString("email"));
  		  
  		  list.add(temp);
  	  }
  	  return list;
    }
    
    public static void updateDetailInDatabase(String name, Contacts contacts) {
    	try {
    		con = ConnectDatabase.getConnection();
    		String query = "Update contacts set last_name = ?, address = ?, city = ?, state = ?, zip = ?, phone_no = ?, email = ? where first_name = ?";
    		PreparedStatement ps = con.prepareStatement(query);
    		ps.setString(1,  contacts.getLastName());
    		ps.setString(2, contacts.getAddress());
    		ps.setString(3, contacts.getCity());
    		ps.setString(4, contacts.getState());
    		ps.setInt(5, contacts.getZip());
    		ps.setString(6, contacts.getPhoneNo());
    		ps.setString(7, contacts.getEmail());
    		ps.setString(8, name);
    		int set = ps.executeUpdate();
    	}
    	catch(Exception e) {
    		System.out.println(e.getMessage());
    	}
    }
    
    public static List<Contacts> getByDate(LocalDate date) throws SQLException{
    	List<Contacts> result = new ArrayList<>();
    	con = ConnectDatabase.getConnection();
    	String query = "Select * from contacts where data = ?";
    	PreparedStatement ps = con.prepareStatement(query);
    	ps.setDate(1, Date.valueOf(date));
    	ResultSet res = ps.executeQuery();
    	
    	while(res.next()) {
    		Contacts temp = new Contacts();
  		  temp.setFirstName(res.getString("first_name"));
  		  temp.setLastName(res.getString("last_name"));
  		  temp.setAddress(res.getString("address"));
  		  temp.setCity(res.getString("city"));
  		  temp.setState(res.getString("state"));
  		  temp.setZip(res.getInt("zip"));
  		  temp.setPhoneNo(res.getString("phone_no"));
  		  temp.setEmail(res.getString("email"));
  		  temp.setDate(LocalDate.parse(res.getDate("date").toString()));
  		  
  		  result.add(temp);
    	}
    	return result;
    }
    
    public static Map<String, Integer> countContactsByState(){
    	Map<String, Integer> map = new HashMap<>();
    	try {
    		con = ConnectDatabase.getConnection();
    		String query = "Select state, COUNT(*) as total_contacts from contacts GROUP BY state";
    		PreparedStatement ps = con.prepareStatement(query);
    		ResultSet res = ps.executeQuery();
    		
    		while(res.next()) {
    			map.put(res.getString("state"), res.getInt("total_contacts"));
    		}
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    	return map;
    }
    
    public static Map<String, Integer> countContactsByCity(){
    	Map<String, Integer> map = new HashMap<>();
    	try {
    		con = ConnectDatabase.getConnection();
    		String query = "Select city, COUNT(*) AS total_contacts from contacts GROUP BY city";
    		PreparedStatement ps = con.prepareStatement(query);
    		ResultSet res = ps.executeQuery();
    		
    		while(res.next()) {
    			map.put(res.getString("city"), res.getInt("total_contacts"));
    		}
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    	return map;
    }
}
