package com.sathya.SecondServlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.GenericServlet;
import javax.servlet.Servlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;

public class Demo extends GenericServlet implements Servlet {
	private static final long serialVersionUID = 1L;

    public Demo() {
       
    }

	public void service(ServletRequest request, ServletResponse response) throws ServletException, IOException {
		
		PrintWriter writer =response.getWriter();
		writer.println("<html><body>");
		writer.println("Hi this is <h1> Second Approach..</h1>");
		writer.println("<br>");
		writer.println("<p style='color:green'>Ashu babu</p> sahab");
		writer.println("</body></html>");
	
	}

}
