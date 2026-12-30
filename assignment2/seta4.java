import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.annotation.WebServlet;

@WebServlet("/login")

public class LoginServlet extends HttpServlet
{
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response)
                       throws IOException, ServletException
    {
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");

        String password = request.getParameter("password");

        if(username.equals("admin") &&
           password.equals("12345"))
        {
            out.println("<h2>Login Successful!</h2>");
            out.println("<h3>Welcome " + username + "</h3>");
        }
        else
        {
            out.println("<h2>Invalid Username or Password!</h2>");
        }
    }
}
