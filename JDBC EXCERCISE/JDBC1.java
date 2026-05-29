package com.jdbc.project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBC1 {

	public static void main(String[] args) throws Exception {


		String name1= "anish";
		String email1= "annibabu123@gmail.com";
		String pass1= "anish@123";
		String gender1= "female";
		String city1= "pryagraj";
		
		
		Class.forName("com.mysql.cj.jdbc.Driver");
	 Connection con =DriverManager.getConnection("jdbc:MySQL://localhost:3306/JDBC_Db","root","Ashu");
		
	   // System.out.println("succes");  
       
		PreparedStatement ps = con.prepareStatement
				("insert into register values ('"+name1+"','"+email1+"', '"+pass1+"','"+gender1+"','"+city1+"')");
	 
		int data =ps.executeUpdate();
	   if (data > 0) {
		   System.out.println("success operation.");
	   }
	   else {
		   System.out.println("failed operation");
	   }

	}

}
