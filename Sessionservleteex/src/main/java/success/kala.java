package success;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/kala")
public class kala extends HttpServlet {
	private static final long serialVersionUID = 1L;
    
    public kala() {
        super();
      
    }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
		
		String email=request.getParameter("email");
		String qualification=request.getParameter("qualification");
		String designation=request.getParameter("designation");
		
		HttpSession session= request.getSession();
		session.setAttribute(email, email);
		session.setAttribute(qualification, qualification);
		session.setAttribute(designation, designation);
		
		PrintWriter writer= response.getWriter();

		
	}

}
