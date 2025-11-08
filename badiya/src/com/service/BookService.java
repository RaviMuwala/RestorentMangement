package com.service;

import java.sql.SQLException;
import java.util.List;

import com.dao.BookDao;
import com.model.Booking;

public class BookService {
	BookDao dao=new BookDao();
	public void insert(Booking b) throws SQLException {
	dao.insert(b);
	
	} 
	 public List<Booking> getAll() throws SQLException{
		 return dao.getAlldata();
		 
	 }
	
	
	

}
