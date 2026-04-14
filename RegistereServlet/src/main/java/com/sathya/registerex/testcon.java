package com.sathya.registerex;

import java.sql.Connection;
import java.sql.DriverManager;


public class testcon {

	public static Connection createconnection() {
	Connection connection = null;
	try {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		connection=DriverManager.getConnection
				("jdbc:oracle:thin:@localhost:1521:xe","ASH","ASH");

	}
	catch(Exception e) {
		e.printStackTrace();
	}
	return connection;
	
}}
