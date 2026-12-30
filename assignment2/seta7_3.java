import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/BookPage2Servlet")
public class BookPage2Servlet extends HttpServlet {

    public void doGet(HttpServletRequest req,
                      HttpServletResponse res)
                      throws IOException {

        PrintWriter out = res.getWriter();

        out.println("<h2>Book Page 2</h2>");

        out.println("<form method='post'>");

        out.println("DBMS: Rs.500 ");
        out.println("<input type='number' name='q3'><br><br>");

        out.println("CN: Rs.250 ");
        out.println("<input type='number' name='q4'><br><br>");

        out.println("<input type='submit' value='Generate Bill'>");

        out.println("</form>");
    }

    public void doPost(HttpServletRequest req,
                       HttpServletResponse res)
                       throws IOException {

        int q3 = Integer.parseInt(req.getParameter("q3"));
        int q4 = Integer.parseInt(req.getParameter("q4"));

        double total2 = q3 * 500 + q4 * 250;

        HttpSession session = req.getSession();

        double total1 = (double) session.getAttribute("page1");

        double grandTotal = total1 + total2;

        PrintWriter out = res.getWriter();

        out.println("<h2>Final Bill</h2>");
        out.println("Customer: " + session.getAttribute("user"));
        out.println("<br>Page 1 Total: " + total1);
        out.println("<br>Page 2 Total: " + total2);
        out.println("<h3>Grand Total: Rs." + grandTotal + "</h3>");
    }
}
