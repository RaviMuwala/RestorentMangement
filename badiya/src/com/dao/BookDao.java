package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.model.*;

public class BookDao {
	
	private String URL="jdbc:mysql://localhost:3306/Booking";
	private String USER="root";
	private String PASS="root";
	
	public  Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL,USER,PASS);
		
		
	}
	public void insert(Booking b) throws SQLException {
		String add ="INSERT INTO student(name,pincode,mobile_no,address) values (?,?,?,?) ";
		Connection con=getConnection();
			PreparedStatement ps= con.prepareStatement(add);
			ps.setString(1, b.getName());
			ps.setString(2, b.getPincode());
			ps.setString(3, b.getMob());
			ps.setString(4, b.getAddress());}
			
    public List<Booking> getAlldata() throws SQLException
    {
    	List<Booking> listref =new ArrayList<>();
    	Connection con=getConnection();
    	String sql ="Select * From student";
    	Statement st = con.createStatement();
    	ResultSet rs =st.executeQuery(sql);
    	while(rs.next()) {
    		int id = rs.getInt("id");
    		String name = rs.getString("name");
    		String pincode = rs.getString("pincode");
    		String mob = rs.getString("mobile_no");
    		String address = rs.getString("address");
    		
    		Booking b= new Booking (id,name,pincode, mob,address);
    		
    		listref.add(b);
    	}
    		return listref;
    			
    	}
    public 
    	
    	
    			
    	
    	
    	
    }
