import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    public void doPost(HttpServletRequest req,
                       HttpServletResponse res)
                       throws IOException {

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if (!user.isEmpty() && !pass.isEmpty()) {

            HttpSession session = req.getSession();

            session.setAttribute("user", user);
            session.setAttribute("total", 0.0);

            res.sendRedirect("BookPage1Servlet");

        } else {
            res.getWriter().println("Invalid Login");
        }
    }
}
