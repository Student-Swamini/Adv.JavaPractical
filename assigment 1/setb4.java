CREATE TABLE STUDENT (
    rollno INT PRIMARY KEY,
    name VARCHAR(50),
    class VARCHAR(20),
    totalmarks INT
);

Student.java:-

import java.sql.*;
import java.util.Scanner;

class Student
{
    public static void main(String args[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        Class.forName("org.postgresql.Driver");

        Connection con = DriverManager.getConnection(
            "jdbc:postgresql://localhost:5432/student_db",
            "postgres", "password");

        Statement st = con.createStatement(
            ResultSet.TYPE_SCROLL_INSENSITIVE,
            ResultSet.CONCUR_UPDATABLE);

        // Update student details

        ResultSet rs = st.executeQuery("SELECT * FROM STUDENT");

        System.out.print("Enter Roll Number to Update: ");
        int r = sc.nextInt();

        boolean found = false;

        while(rs.next())
        {
            if(rs.getInt("rollno") == r)
            {
                System.out.print("Enter New Name: ");
                String name = sc.next();

                System.out.print("Enter New Marks: ");
                int marks = sc.nextInt();

                rs.updateString("name", name);
                rs.updateInt("totalmarks", marks);

                rs.updateRow();

                System.out.println("Record Updated Successfully!");

                found = true;
                break;
            }
        }

        if(!found)
            System.out.println("Record Not Found!");

        rs.close();

        // Delete student record

        ResultSet rs2 = st.executeQuery("SELECT * FROM STUDENT");

        System.out.print("Enter Roll Number to Delete: ");
        int no = sc.nextInt();

        found = false;

        while(rs2.next())
        {
            if(rs2.getInt("rollno") == no)
            {
                rs2.deleteRow();

                System.out.println("Record Deleted Successfully!");

                found = true;
                break;
            }
        }

        if(!found)
            System.out.println("Record Not Found!");

        rs2.close();
        st.close();
        con.close();
        sc.close();
    }
}
