// Using: https://github.com/xerial/sqlite-jdbc
// Run: javac UpdTest.java && java -classpath ".:sqlite-jdbc-3.55.0.0.jar" UpdTest

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UpdTest
{
    public static void main(String[] args)
    {
        String sno = "101"; // autoincrement (serial unique) would be better

        try (Connection connection = DriverManager.getConnection("jdbc:sqlite:../kadai41/sample.db"))
        {
            if (find_sno(connection, sno))
            {
                System.out.println("sno " + sno + " already exists.");
                return;
            }

            // Insert
            String insertSql = "insert into student (sno, name, address, age) values (?, ?, ?, ?)";
            try (PreparedStatement prepStatement = connection.prepareStatement(insertSql))
            {
                prepStatement.setQueryTimeout(30);
                prepStatement.setString(1, sno);
                prepStatement.setString(2, "Someone");
                prepStatement.setString(3, "Somewhere");
                prepStatement.setInt(4, 123);
                System.out.println("Inserted rows: " + prepStatement.executeUpdate());
            }

            // Print students after insert
            System.out.println("--- After insert ---");
            print_students(connection, sno);

            // update
            String updateSql = "update student set address = ? where sno = ?";
            try (PreparedStatement ps = connection.prepareStatement(updateSql))
            {
                ps.setQueryTimeout(30);
                ps.setString(1, "Osaka");
                ps.setString(2, sno);
                System.out.println("Updated rows: " + ps.executeUpdate());
            }

            //Print students
            System.out.println("--- After update ---");
            print_students(connection, sno);
        }
        catch (SQLException e)
        {
            e.printStackTrace(System.err);
        }
    }

    private static boolean find_sno(Connection connection, String sno) throws SQLException
    {
        boolean found = false;
        try (PreparedStatement ps = connection.prepareStatement("select * from student where sno = ?"))
        {
            ps.setQueryTimeout(30);
            ps.setString(1, sno);
            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                    found = true;
            }
        }
        return found;
    }

    private static void print_students(Connection connection, String sno) throws SQLException
    {
        try (PreparedStatement ps = connection.prepareStatement("select * from student where sno = ?"))
        {
            ps.setQueryTimeout(30);
            ps.setString(1, sno);
            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    System.out.println("number = " + rs.getString("sno"));
                    System.out.println("name = " + rs.getString("name"));
                    System.out.println("address = " + rs.getString("address"));
                    System.out.println("age = " + rs.getInt("age"));
                    System.out.println();
                }
            }
        }
    }
}