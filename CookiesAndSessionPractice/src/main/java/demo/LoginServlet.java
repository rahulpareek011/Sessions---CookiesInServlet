package demo;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet{
	@Override
	public void init() throws ServletException {
		
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String fn = req.getParameter("first_name");
		String ln = req.getParameter("last_name");
		
		// Create a session object if it is already not  created.
		HttpSession session = req.getSession(true);//create dynamic array have no index & we don't know size
		
		
		session.setAttribute("firstName", fn);
		session.setAttribute("lastName", ln);
		
		session.setMaxInactiveInterval(10);
		
		resp.setContentType("text/html");
		PrintWriter out = resp.getWriter();
		out.print(fn);
		out.print(ln);
		out.print("<br><a href='SecSessionServletDemo'>Go to next Servlet</a>");
	}
	
	@Override
	public void destroy() {
		
	}
}
