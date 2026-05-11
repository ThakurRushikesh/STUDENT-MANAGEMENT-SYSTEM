import java.sql.*;

public class DBHelper {

    private Connection con;

    public DBHelper() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root",
                    "Pass@123");

            System.out.println("Database Connected");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Insert Student
    public void insertStudent(Student s) {

        try {

            String query =
                    "INSERT INTO students VALUES(?,?,?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, s.getId());
            ps.setString(2, s.getName());
            ps.setString(3, s.getCourse());

            ps.executeUpdate();

            System.out.println("Student Inserted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}