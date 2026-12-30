CREATE TABLE customer (
    cno INT PRIMARY KEY,
    cname VARCHAR(100),
    email VARCHAR(100),
    city VARCHAR(50)
);

INSERT INTO customer VALUES (101, 'Aarav Kulkarni', 'aarav@example.com', 'Pune');




import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet("/SearchServlet")
public class SearchServlet extends HttpServlet {

    public void doGet(HttpServletRequest req,
                      HttpServletResponse res)
                      throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        int cno = Integer.parseInt(req.getParameter("cno"));

        try {
            Class.forName("org.postgresql.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:postgresql://localhost:5432/postgres",
                "postgres",
                "your_password"
            );

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM customer WHERE cno=?"
            );

            ps.setInt(1, cno);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                out.println("<h2>Customer Details</h2>");

                out.println("Customer No: " + rs.getInt("cno") + "<br>");
                out.println("Name: " + rs.getString("cname") + "<br>");
                out.println("Email: " + rs.getString("email") + "<br>");
                out.println("City: " + rs.getString("city"));

            } else {
                out.println("Customer Not Found");
            }

            con.close();

        } catch (Exception e) {
            out.println(e);
        }
    }
}
