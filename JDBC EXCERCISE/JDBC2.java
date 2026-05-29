package com.jdbc.project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBC2 {

	public static void main(String[] args) throws Exception {
		

	
		Class.forName("com.mysql.cj.jdbc.Driver");
	 Connection con =DriverManager.getConnection("jdbc:MySQL://localhost:3306/JDBC_Db","root","Ashu");
		
	   // System.out.println("success");  
       
		PreparedStatement ps = con.prepareStatement("insert into register values ('anish','anni111@gmail.com', 'anish@123','male','delhi')");
	 
		int data =ps.executeUpdate();
	   if (data > 0) {
		   System.out.println("success operation.");
	   }
	   else {
		   System.out.println("failed operation");
	   }
	}

}

		
		
			
		
		
		
		
		