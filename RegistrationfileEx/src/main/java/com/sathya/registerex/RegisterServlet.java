package com.sathya.registerex;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    
    public RegisterServlet() {
       
    }


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
	
		response.setContentType("text/html");
		PrintWriter writer = response.getWriter();
		
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		String[] qualification = request.getParameterValues("qualification");
		
		String gender = request.getParameter("gender");
		
		String[] technologies = request.getParameterValues("technologies");
		
		String type = request.getParameter("type");
		
		String[] address = request.getParameterValues("address");
		
		String comments = request.getParameter("comments");
		
		//conversion of String[] into String format
		
		String finalqual = String.join(",", qualification);
		String finaltech = String.join(",", technologies);
		String finaladdr = String.join(",",address);
		
		//Add the Response into response 
		writer.println("<html><body bgcolor='yellow'>");
		writer.println("User name..."+username);
		writer.println("<br><br>");
		writer.println("User Password..."+password);
		writer.println("<br><br>");
		writer.println("User Qualifications..."+finalqual);
		writer.println("<br><br>");
		writer.println("User Gender..."+gender);
		writer.println("<br><br>");
		writer.println("Usser Technologies..."+finaltech);
		writer.println("<br><br>");
		writer.println("User Type..."+type);
		writer.println("<br><br>");
		writer.println("User Address..."+finaladdr);
		writer.println("<br><br>");
		writer.println("Student Comments..."+comments);
		writer.println("</body></html>");
	}
}










