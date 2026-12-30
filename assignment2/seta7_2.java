import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/BookPage1Servlet")
public class BookPage1Servlet extends HttpServlet {

    public void doGet(HttpServletRequest req,
                      HttpServletResponse res)
                      throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<h2>Book Page 1</h2>");

        out.println("<form method='post'>");

        out.println("Java: Rs.300 ");
        out.println("<input type='number' name='q1'><br><br>");

        out.println("Python: Rs.450 ");
        out.println("<input type='number' name='q2'><br><br>");

        out.println("<input type='submit' value='Next'>");
        out.println("</form>");
    }

    public void doPost(HttpServletRequest req,
                       HttpServletResponse res)
                       throws IOException {

        int q1 = Integer.parseInt(req.getParameter("q1"));
        int q2 = Integer.parseInt(req.getParameter("q2"));

        double total = q1 * 300 + q2 * 450;

        HttpSession session = req.getSession();
        session.setAttribute("page1", total);

        res.sendRedirect("BookPage2Servlet");
    }
}
