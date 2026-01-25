package cookies;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;;

@WebServlet("/CookieDemo")
public class CookieDemo extends HttpServlet{
	@Override
	public void init() throws ServletException {
		
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		//creating coookie for first name & last name
		Cookie firstName = new Cookie("first_name",req.getParameter("first_name"));
		Cookie lastName = new Cookie("last_name",req.getParameter("last_name"));
		
		// setting age of cookie for 1 hour
		firstName.setMaxAge(60*60*24);
		lastName.setMaxAge(60*60*24);
		
		//adding both cookie in response header
		resp.addCookie(firstName);
		resp.addCookie(lastName);
		
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		out.print("<p>First Name: </p>"+req.getParameter("first_name"));
		out.print("<p>Last Name: </p>"+req.getParameter("last_name"));
	}
	
	@Override
	public void destroy() {
		
	}
}
