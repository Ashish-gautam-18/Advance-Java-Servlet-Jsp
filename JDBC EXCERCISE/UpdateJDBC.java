package com.jdbc.project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateJDBC {
	public static void main(String[] args) throws Exception {
		String city1= "NewYork";
		String email1= "raj123@gmail.com";

		
		Class.forName("com.mysql.cj.jdbc.Driver");
	 Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/JDBC_Db","root","Ashu");
		
	   // System.out.println("succes");  
	   
		PreparedStatement ps = con.prepareStatement
				("update Register set city=? where email=? ");
	 
		ps.setString(1, city1);
		ps.setString(2, email1);
		
		int i =ps.executeUpdate();
	   if (i > 0) {
		   System.out.println("success update operation.");
	   }
	   else {
		   System.out.println("failed update operation");
	   }
	}
	}

