package taskpractice;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Result")
public class Result extends HttpServlet{
	@Override
	public void init() throws ServletException {
		
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Cookie cookie = null;
		Cookie[] cookies = null;
		
		String studName = null;
		String studClass = null;
		String studAddress = null;
		
		PrintWriter out = resp.getWriter();
		
		if(req.getCookies()!=null) {
			cookies = req.getCookies();
			for(int i=0;i<cookies.length;i++) {
				cookie = cookies[i];
				if(cookie.getName().equals("studentName")) {
					studName = cookie.getValue();
				}
				if(cookie.getName().equals("studentClass")) {
					studClass = cookie.getValue();
				}
				if(cookie.getName().equals("studentAddress")) {
					studAddress = cookie.getValue();
				}
			}
		}
		
		if (studName == null || studClass == null || studAddress == null) {
            out.print("<h3>Student details required!</h3>");
            out.print("<a href='student.html'>Fill Student Details</a>");
            return;
        }
		
		 // Read Marks
        int hindi = Integer.parseInt(req.getParameter("hindi"));
        int english = Integer.parseInt(req.getParameter("english"));
        int math = Integer.parseInt(req.getParameter("math"));
        int science = Integer.parseInt(req.getParameter("science"));
        int sst = Integer.parseInt(req.getParameter("sst"));
        int sanskrit = Integer.parseInt(req.getParameter("sanskrit"));

        // Result Calculation
        int total = hindi + english + math + science + sst + sanskrit;
        double percentage = total / 6.0;

        boolean pass = hindi >= 35 && english >= 35 && math >= 35
                     && science >= 35 && sst >= 35 && sanskrit >= 35;

        String result = pass ? "PASS" : "FAIL";

        // ---------- Output Structure ----------
        out.print("<html>");
        out.print("<head><title>Result</title></head>");
        out.print("<body>");

        out.print("<h2>Student Result</h2>");

        out.print("<h3>Student Details</h3>");
        out.print("<p>Name : " + studName + "</p>");
        out.print("<p>Class : " + studClass + "</p>");
        out.print("<p>Address : " + studAddress + "</p>");

        out.print("<h3>Marks</h3>");
        out.print("<table border='1' cellpadding='8'>");
        out.print("<tr><th>Subject</th><th>Marks</th></tr>");
        out.print("<tr><td>Hindi</td><td>" + hindi + "</td></tr>");
        out.print("<tr><td>English</td><td>" + english + "</td></tr>");
        out.print("<tr><td>Math</td><td>" + math + "</td></tr>");
        out.print("<tr><td>Science</td><td>" + science + "</td></tr>");
        out.print("<tr><td>SST</td><td>" + sst + "</td></tr>");
        out.print("<tr><td>Sanskrit</td><td>" + sanskrit + "</td></tr>");
        out.print("</table>");

        out.print("<h3>Summary</h3>");
        out.print("<p>Total Marks : " + total + "</p>");
        out.print("<p>Percentage : " + percentage + "%</p>");
        out.print("<p>Result : <b>" + result + "</b></p>");

        out.print("</body>");
        out.print("</html>");
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}
	
	@Override
	public void destroy() {
		
	}
}
