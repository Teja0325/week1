package jdbc;

import java.sql.*;

public class Delete {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/fsd";
        String user = "root";
        String password = "root";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();
            String sql = "delete FROM employee_data WHERE employee_id = 113";
            int rows = stmt.executeUpdate(sql);

            System.out.println(rows + " Record Deleted Successfully");

            ResultSet rs = stmt.executeQuery("SELECT * FROM employee_data");

            System.out.println("\nEmployee Details");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("employee_id") + " "
                        + rs.getString("first_name") + " "
                        + rs.getString("last_name") + " "
                        + rs.getString("date_of_birth") + " "
                        + rs.getString("gender") + " "
                        + rs.getString("hire_date") + " "
                        + rs.getString("department") + " "
                        + rs.getString("job_title") + " "
                        + rs.getDouble("salary") + " "
                        + rs.getString("email") + " "
                        + rs.getString("phone_number") + " "
                        + rs.getString("city") + " "
                        + rs.getString("state") + " "
                        + rs.getString("country") + " "
                        + rs.getString("education_level") + " "
                        + rs.getInt("years_of_experience")
                );
            }
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}