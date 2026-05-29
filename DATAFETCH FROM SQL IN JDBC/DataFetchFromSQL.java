package com.jdbc.datafetch;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.mysql.cj.xdevapi.Statement;

public class DataFetchFromSQL {

	public static void main(String[] args)throws Exception{
		
		
		Class.forName("com.mysql.cj.jdbc.Driver");
		 Connection con = DriverManager.getConnection("jdbc:MySQL://localhost:3306/JDBC_Db","root","Ashu");
		   
			PreparedStatement ps = con.prepareStatement ("select * from Register");
		   
			ResultSet rs= ps.executeQuery();
			while (rs.next()) {
				
				String name1=rs.getString("name");
				System.out.println("Name :" + name1);
				String email1=rs.getString("email");
				System.out.println("Email :" + email1);
				String pass1=rs.getString("password");
				System.out.println("Password :" + pass1);
				String gender1=rs.getString("gender");
				System.out.println("Gender :" + name1);
				String city1=rs.getString("city");
				System.out.println("City :" + city1);
		
			}
			con.close();
		
		}
		}

