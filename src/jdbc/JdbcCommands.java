package jdbc;

import java.sql.*;

public class JdbcCommands {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/fsd";
        String user = "root";
        String password = "root";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, password);

            Statement stmt = con.createStatement();

            ResultSet rs = stmt.executeQuery("SELECT * FROM employee_data");

            while (rs.next()) {
                System.out.println(rs.getInt("employee_id") + " "
                        + rs.getString("first_name") + " "
                        + rs.getDouble("salary"));
            }

            int rows = stmt.executeUpdate("UPDATE employee_data SET salary=70000 WHERE employee_id=113");
            System.out.println(rows + " Record Updated");

            rs = stmt.executeQuery("SELECT * FROM employee_data WHERE department='IT'");

            while (rs.next()) {
                System.out.println(rs.getInt("employee_id") + " "
                        + rs.getString("first_name") + " "
                        + rs.getString("department"));
            }

            rs = stmt.executeQuery("SELECT * FROM employee_data ORDER BY salary DESC");

            while (rs.next()) {
                System.out.println(rs.getInt("employee_id") + " "
                        + rs.getString("first_name") + " "
                        + rs.getDouble("salary"));
            }

            rs = stmt.executeQuery("SELECT * FROM employee_data WHERE salary BETWEEN 30000 AND 70000");

            while (rs.next()) {
                System.out.println(rs.getInt("employee_id") + " "
                        + rs.getString("first_name") + " "
                        + rs.getDouble("salary"));
            }

            rs = stmt.executeQuery("SELECT COUNT(*) AS total FROM employee_data");

            if (rs.next()) {
                System.out.println("Total Employees = " + rs.getInt("total"));
            }

            rs = stmt.executeQuery("SELECT MIN(salary) AS minSalary FROM employee_data");

            if (rs.next()) {
                System.out.println("Minimum Salary = " + rs.getDouble("minSalary"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}