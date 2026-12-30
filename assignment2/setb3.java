import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/HitCounterServlet")
public class HitCounterServlet extends HttpServlet {

    public void doGet(HttpServletRequest req, HttpServletResponse res)
    throws IOException {

        res.setContentType("text/html");

        PrintWriter out = res.getWriter();

        HttpSession session = req.getSession();

        Integer count = (Integer) session.getAttribute("hits");

        if (count == null) {
            count = 1;
        } else {
            count++;
        }

        session.setAttribute("hits", count);

        out.println("<h2>Page Hit Counter</h2>");
        out.println("Page visited " + count + " times.");
    }
}
