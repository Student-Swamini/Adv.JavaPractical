CREATE TABLE EMP (
    empid INT PRIMARY KEY,
    empname VARCHAR(50),
    empaddress VARCHAR(100),
    empcontact VARCHAR(15),
    empage INT
);

CREATE TABLE INVESTOR (
    invno INT PRIMARY KEY,
    invname VARCHAR(50),
    invdate DATE,
    invamt NUMERIC(10,2)
);

INSERT INTO EMP VALUES
(1, 'Rahul', 'Pune', '9876543210', 22),
(2, 'Amit', 'Mumbai', '9876543211', 23),
(3, 'Priya', 'Nashik', '9876543212', 21),
(4, 'Sneha', 'Pune', '9876543213', 22);

INSERT INTO INVESTOR VALUES
(101, 'Rahul', '2026-01-10', 50000),
(102, 'Karan', '2026-01-12', 70000),
(103, 'Priya', '2026-01-15', 60000);


import java.sql.*;
import java.util.Scanner;

class Investment
{
    public static void main(String args[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter PostgreSQL Password: ");
        String password = sc.nextLine();

        Class.forName("org.postgresql.Driver");

        Connection con = DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/student_db",
            "postgres", "");

        Statement st = con.createStatement();

        // Display distinct names of employees and investors

        System.out.println("\nList of Employees and Investors:");

        String q1 = "SELECT empname AS name FROM EMP " +
                    "UNION " +
                    "SELECT invname AS name FROM INVESTOR " +
                    "ORDER BY name";

        ResultSet rs = st.executeQuery(q1);

        while(rs.next())
        {
            System.out.println(rs.getString("name"));
        }

        rs.close();

        // Display employees who are not investors

        System.out.println("\nEmployees who are not Investors:");

        String q2 = "SELECT empname FROM EMP " +
                    "EXCEPT " +
                    "SELECT invname FROM INVESTOR " +
                    "ORDER BY empname";

        ResultSet rs2 = st.executeQuery(q2);

        while(rs2.next())
        {
            System.out.println(rs2.getString("empname"));
        }

        rs2.close();

        st.close();
        con.close();
        sc.close();
    }
}
