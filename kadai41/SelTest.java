// Using: https://github.com/xerial/sqlite-jdbc
// Run: javac SelTest.java & java -classpath ".:sqlite-jdbc-3.55.0.0.jar" SelTest

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelTest
{
    public static void main(String[] args)
    {
        try
        (
          Connection connection = DriverManager.getConnection("jdbc:sqlite:sample.db");
          Statement statement = connection.createStatement();
        )
        {
            statement.setQueryTimeout(30);

            ResultSet rs = statement.executeQuery("select * from student");
            while(rs.next())
            {
                System.out.println("number = " + rs.getString("sno"));
                System.out.println("name = " + rs.getString("name"));
                System.out.println("address = " + rs.getString("address"));
                System.out.println("age = " + rs.getInt("age"));
                System.out.println();
            }
        }
        catch(SQLException e)
        {
            e.printStackTrace(System.err);
        }
    }
}