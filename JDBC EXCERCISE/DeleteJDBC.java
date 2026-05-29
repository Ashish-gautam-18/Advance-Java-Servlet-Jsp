package com.jdbc.project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteJDBC {

	public static void main(String[] args) throws Exception {
	
		String email1= "annibabu123@gmail.com";

		
		Class.forName("com.mysql.cj.jdbc.Driver");
	 Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/JDBC_Db","root","Ashu");
		
	   // System.out.println("succes");  
	   
		PreparedStatement ps = con.prepareStatement
				("delete from Register where email=? ");
	 
	
		ps.setString(1, email1);
		
		int i =ps.executeUpdate();
	   if (i > 0) {
		   System.out.println("success update operation.");
	   }
	   else {
		   System.out.println("failed update operation");
	   }
	}
	}

