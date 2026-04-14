package PersoinfoServlete;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/Test")
public class Test extends HttpServlet {
	private static final long serialVersionUID = 1L;

    
    public Test() {
       
    }

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		doGet(request, response);
		
		String name = request.getParameter("name");
		Double age =Double.parseDouble (request.getParameter("age"));
		String Location = request.getParameter("location");
		
		    HttpSession session=request.getSession();
		    session.setAttribute("name",name);
		    session.setAttribute("age", age);
		    session.setAttribute("location", Location);
		    
          RequestDispatcher rd= request.getRequestDispatcher("personal.html");
          rd.forward(request, response);
		
	}

}
