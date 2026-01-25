package demo;


import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/SessionTrackDemo")
public class SessionTrackDemo extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String fname = req.getParameter("first_name");
        String lname = req.getParameter("last_name");

        HttpSession session = req.getSession(true);

        session.setAttribute("firstName", fname);
        session.setAttribute("lastName", lname);

        Date creationTime = new Date(session.getCreationTime());
        Date lastAccessedTime = new Date(session.getLastAccessedTime());

        String title;
        Integer visitCount = (Integer) session.getAttribute("visitCount");
        String userID = (String) session.getAttribute("userID");

        if (session.isNew()) {
            title = "Welcome to my website";
            userID = "ABCD";
            visitCount = 1;
            session.setAttribute("userID", userID);
        } else {
            title = "Welcome Back to my website";
            visitCount++;
        }

        session.setAttribute("visitCount", visitCount);

        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        out.println("<html><head><title>" + title + "</title></head>");
        out.println("<body bgcolor='#f0f0f0'>");
        out.println("<h1 align='center'>" + title + "</h1>");
        out.println("<h2 align='center'>Session Information</h2>");

        out.println("<table border='1' align='center'>");
        out.println("<tr bgcolor='#949494'><th>Session Info</th><th>Value</th></tr>");

        out.println("<tr><td>ID</td><td>" + session.getId() + "</td></tr>");
        out.println("<tr><td>Creation Time</td><td>" + creationTime + "</td></tr>");
        out.println("<tr><td>Last Accessed Time</td><td>" + lastAccessedTime + "</td></tr>");
        out.println("<tr><td>User ID</td><td>" + userID + "</td></tr>");
        out.println("<tr><td>Visit Count</td><td>" + visitCount + "</td></tr>");

        out.println("</table>");
        out.println("</body></html>");
    }
}
