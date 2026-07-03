package jdbc;

import java.sql.*;

public class Jdbc {

    public static void main(String[] args) {
        

        String url = "jdbc:mysql://localhost:3306/fsd";
        String user = "root";
        String password = "root";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(url, user, password);
            Statement stmt = con.createStatement();
            String sql = "INSERT INTO employee_data "
                    + "(employee_id, first_name, last_name, date_of_birth, gender, hire_date, department, job_title, salary, email, phone_number, city, state, country, education_level, years_of_experience) "
                    + "VALUES "
                    + "(113, 'Ravi', 'Kumar', '2001-08-15', 'Male', '2026-06-30', 'IT', 'Software Developer', 65000, 'ravi@gmail.com', '9876543210', 'Hyderabad', 'Telangana', 'India', 'Bachelor', 2)";

            int rows = stmt.executeUpdate(sql);

            System.out.println(rows + " Record Inserted Successfully");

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