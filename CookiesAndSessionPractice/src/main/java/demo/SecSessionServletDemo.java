package demo;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

//This page will only live for 10 seconds coz here i'm getting the session where setMaxInactiveInterval is only 10 second

@WebServlet("/SecSessionServletDemo")
public class SecSessionServletDemo extends HttpServlet{

	@Override
	public void init() throws ServletException {
		
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);//give null if session is null
		PrintWriter out = resp.getWriter();
		if(session==null) {
			out.print("<p>Session expired or not found</p>");
			out.print("<a href='index.html'>Login Again</a>");
			return;
		}

	    out.print("<p>First Name: " + session.getAttribute("firstName") + "</p>");
	    out.print("<p>Last Name: " + session.getAttribute("lastName") + "</p>");
	}
	
	
	@Override
	public void destroy() {
		
	}
}
