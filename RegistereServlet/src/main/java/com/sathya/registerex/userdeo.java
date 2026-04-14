package com.sathya.registerex;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class userdeo {
	static Connection connection= testcon.createconnection();
	

	public static int save(String name, String password, String email, String address) {
		int rowcount=0;
		try {
			
			PreparedStatement ps= connection.prepareStatement("insert into emp1 values(?,?,?,?)");
			ps.setString(1,name);
			ps.setString(2,password);
			ps.setString(3,email);
			ps.setString(4,address);
			rowcount=ps.executeUpdate();
		}
		catch (Exception e) {
e.printStackTrace();
		}return rowcount;
	}

}
