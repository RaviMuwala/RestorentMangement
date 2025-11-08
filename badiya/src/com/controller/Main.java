package com.controller;
	
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.model.Booking;
import com.service.BookService;

public class Main {
	public static void main(String args[]) throws SQLException
	{
		Scanner sc = new Scanner(System.in);
		
		BookService bs=new BookService();
		
		
		
			
		while(true) {
		
		System.out.println ("\n--Book service:-- ");
		System.out.println ("1 Book order: ");
		System.out.println ("2 Student Book detail: ");
		System.out.println ("3 Update drtail: ");
		System.out.println ("4 delete book");
		System.out.println ("5 exit ");
		System.out.println ("7 Enter choice ");
		int choice= sc.nextInt();
		sc.nextLine();

		switch (choice) {
		case 1: 
			System.out.println ("Enter your name: ");
			String name = sc.nextLine();
			System.out.println ("Enter your pincode : ");
			String pincode = sc.nextLine();
			System.out.println ("Enter your Address: ");
			String address = sc.nextLine();			
			System.out.println ("Enter your Mobile No.: ");
			String mobile = sc.nextLine();
			System.out.println("Data inserted Sucessfully");
			
			
    
			Booking booking = new Booking();
			booking.setName(name);
			booking.setAddress(address);
			booking.setMob(mobile);
			booking.setPincode(pincode);

			List<Booking> list = new ArrayList<>();
			
			list.add(booking);
						
			case 2: 
				List<Booking> list1= bs.getAll();
				for(Booking x:list1) {
					System.out.println(x);
					System.out.println("aa gyi sab");
				}
				
				
		}    
		
		}
	}
	
	}


