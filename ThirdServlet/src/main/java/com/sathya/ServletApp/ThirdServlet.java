
package com.sathya.ServletApp;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


public class ThirdServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public ThirdServlet() {
        // TODO Auto-generated constructor stub
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
response.setContentType("text/html");		
		PrintWriter Writer = response.getWriter();
		Writer.println("this is 3rd approach");
		Writer.println("<br></br>");	
		Writer.println("this is doget () method");
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		PrintWriter Writer = response.getWriter();
		Writer.println("this is 3rd approach");
		Writer.println("<br></br>");	
		Writer.println("this is dopost () method");

		
		
	}

}












