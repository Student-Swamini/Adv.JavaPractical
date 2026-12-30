import java.io.*;
import java.util.Date;
import javax.servlet.*;
import javax.servlet.http.*;

public class DateTimeServlet extends HttpServlet
{
    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
                      throws IOException, ServletException
    {
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        Date d = new Date();

        out.println("<html>");
        out.println("<body>");
        out.println("<h2>Current Date and Time</h2>");
        out.println("<h3>" + d + "</h3>");
        out.println("</body>");
        out.println("</html>");
    }
}
