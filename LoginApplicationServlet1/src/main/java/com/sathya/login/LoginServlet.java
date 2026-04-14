package com.sathya.login;

import java.io.IOException;
import java.io.PrintWriter;
import java.lang.reflect.Parameter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public LoginServlet() {
  
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.getWriter().append("Served at: ").append(request.getContextPath());
	
		response.setContentType("Text/html");
	PrintWriter writer= response.getWriter();
	String username=request.getParameter ("username");
	String password= request.getParameter ("password");
	
	if(username.equalsIgnoreCase("Ashish")&& password.equals("Ash@123"))
	{
		writer.println("Login Successfulll.. "+ username);
		
	}
	
	else {
		writer.println("Login fail.... "+ username);
	}
	}

	
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
