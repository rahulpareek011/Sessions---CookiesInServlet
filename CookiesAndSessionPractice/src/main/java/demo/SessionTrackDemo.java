package demo;

import java.io.IOException;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/SessionTrackDemo")
public class SessionTrackDemo extends HttpServlet{
	@Override
	public void init() throws ServletException {
		
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String fname = req.getParameter("first_name");
		String lname = req.getParameter("last_name");
		
		HttpSession session = req.getSession(true);
		
		session.setAttribute("firstName", fname);
		session.setAttribute("lastName", lname);
		
		Date creationTime = new Date(session.getCreationTime());
		Date lastAccessedTime = new Date(session.getLastAccessedTime());
	}
	
	@Override
	public void destroy() {
		
	}
}
