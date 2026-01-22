package taskpractice;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/StudentCookieServlet")
public class StudentCookieServlet extends HttpServlet{
	@Override
	public void init() throws ServletException {
		// TODO Auto-generated method stub
		super.init();
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String sName = req.getParameter("student_name");
		String sClass = req.getParameter("student_class");
		String sAddress = req.getParameter("student_address");
		
		Cookie c1 = new Cookie("studentName",sName);
		Cookie c2 = new Cookie("studentClass",sClass);
		Cookie c3 = new Cookie("studentAddress",sAddress);
		
		resp.addCookie(c1);
		resp.addCookie(c2);
		resp.addCookie(c3);
		
		resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.print("<html>");
        out.print("<head>");
        out.print("<title>Student Marks Form</title>");
        out.print("</head>");
        out.print("<body>");

        out.print("<h2>Enter Marks</h2>");

        out.print("<form action='/CookiesAndSessionPractice/Result' method='post'>");

        out.print("Hindi: <input type='number' name='hindi' min='0' max='100' required><br><br>");
        out.print("English: <input type='number' name='english' min='0' max='100' required><br><br>");
        out.print("Math: <input type='number' name='math' min='0' max='100' required><br><br>");
        out.print("Science: <input type='number' name='science' min='0' max='100' required><br><br>");
        out.print("SST: <input type='number' name='sst' min='0' max='100' required><br><br>");
        out.print("Sanskrit: <input type='number' name='sanskrit' min='0' max='100' required><br><br>");

        out.print("<input type='submit' value='View Result'>");

        out.print("</form>");

        out.print("</body>");
        out.print("</html>");
    }
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}
	
	@Override
	public void destroy() {
		// TODO Auto-generated method stub
		super.destroy();
	}
}
