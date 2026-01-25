package cookies;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/readCookiesDemo")
public class readCookiesDemo extends HttpServlet{
	@Override
	public void init() throws ServletException {
		
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Cookie cookie = null;
		Cookie[] cookies = null;
		
		cookies = req.getCookies();
		PrintWriter out = resp.getWriter();
		if(cookies!=null) {
			out.print("<p>Found Cookies Name & Value</p><br/>");
			
			for(int i = 0;i<cookies.length;i++) {
				cookie = cookies[i];
				out.print("<br/>Cookie Name: "+cookie.getName());
				out.print("<br/>Cookie Value: "+cookie.getValue());
			}
		}else {
			out.print("<p>Cookies not found</p>");
		}
	}
	
	@Override
	public void destroy() {
		
	}
}
