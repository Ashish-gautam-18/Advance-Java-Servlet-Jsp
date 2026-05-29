package com.jdbc.project;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class JDBC3 {
public static void main(String[] args) throws Exception {
	String name1= "Rajnish";
	String email1= "raj123@gmail.com";
	String pass1= "Raju@123";
	String gender1= "male";
	String city1= "Bangaluru";
	
	
	Class.forName("com.mysql.cj.jdbc.Driver");
 Connection con =DriverManager.getConnection("jdbc:MySQL://localhost:3306/JDBC_Db","root","Ashu");
	
   // System.out.println("succes");  
   
	PreparedStatement ps = con.prepareStatement
			("insert into register values (?,?,?,?,?)");
 
	ps.setString(1, name1);
	ps.setString(2, email1);
	ps.setString(3, pass1);
	ps.setString(4, gender1);
	ps.setString(5, city1);
	
	int data =ps.executeUpdate();
   if (data > 0) {
	   System.out.println("success operation.");
   }
   else {
	   System.out.println("failed operation");
   }
}
}
	
