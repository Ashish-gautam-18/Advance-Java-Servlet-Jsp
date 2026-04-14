package com.sathya.registerex;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Servlet")
public class Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public Servlet() {
      
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {	
		response.setContentType("text/html");
		PrintWriter writer=response.getWriter();
		String name =request.getParameter("name");
		String password =request.getParameter("password");
		String Email =request.getParameter("Email");
		String Address =request.getParameter("Address");

		int count =userdeo.save(name,password,Email,Address);
		if (count>0) {
			writer.println("data inserted successfully");
			writer.println("sucess");
		}else {
			writer.println("data not inserted successfully");
			writer.println("fail please check");
		}
	}
		}
		
