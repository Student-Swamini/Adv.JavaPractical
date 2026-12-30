import java.io.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class GreetingServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        Calendar cal = Calendar.getInstance();

        int hour = cal.get(Calendar.HOUR_OF_DAY);

        String message;

        if (hour >= 5 && hour < 12) {
            message = "Good Morning";
        }
        else if (hour >= 12 && hour < 17) {
            message = "Good Afternoon";
        }
        else if (hour >= 17 && hour < 21) {
            message = "Good Evening";
        }
        else {
            message = "Good Night";
        }

        out.println("<html>");
        out.println("<body>");
        out.println("<h2>" + message + "</h2>");
        out.println("</body>");
        out.println("</html>");
    }
}
