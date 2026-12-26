import java.sql.*;
public class StudentJDBC {
    static final String URL = "jdbc:mysql://localhost:3306/white";
    static final String USER = "root";
    static final String PASSWORD = "123456789@";
    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
            Statement st = con.createStatement();

            // i) Create Student table
            String createTable = "CREATE TABLE IF NOT EXISTS Student (" +
                                 "srollno INT PRIMARY KEY, " +
                                 "sname VARCHAR(50), " +
                                 "smarks INT)";
            st.executeUpdate(createTable);
            System.out.println("Student table created successfully.");

            // ii) Insert three rows
            st.executeUpdate("INSERT INTO Student VALUES (1001,'Anjali',99)");
            st.executeUpdate("INSERT INTO Student VALUES (1008,'Rahul',45)");
            st.executeUpdate("INSERT INTO Student VALUES (1002,'Balaji',75)");
            System.out.println("Three records inserted successfully.");

            // iii) Display all rows
            System.out.println("\nAll Student Records:");
            ResultSet rs = st.executeQuery("SELECT * FROM Student");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("srollno") + "\t" +
                    rs.getString("sname") + "\t" +
                    rs.getInt("smarks"));
            }
  
            // iv) Students with marks > 50
            System.out.println("\nStudents Scoring More Than 50:");
            rs = st.executeQuery("SELECT * FROM Student WHERE smarks > 50");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("srollno") + "\t" +
                    rs.getString("sname") + "\t" +
                    rs.getInt("smarks"));
            }

            // v) Increase marks of students scoring less than 50 by 4
            int updatedRows = st.executeUpdate("UPDATE Student SET smarks = smarks + 4 WHERE smarks < 50");
            System.out.println("\nMarks increased by 4 for " + updatedRows + " student(s).");
            // Display updated records
            System.out.println("\nStudent Records After Marks Update:");
            rs = st.executeQuery("SELECT * FROM Student");
            while (rs.next()) {
                System.out.println(
                    rs.getInt("srollno") + "\t" +
                    rs.getString("sname") + "\t" +
                    rs.getInt("smarks")
                );
            }

            // vi) Delete student with roll number 1008
            int rows = st.executeUpdate("DELETE FROM Student WHERE srollno = 1008");
            if (rows > 0)
                System.out.println("\nStudent with Roll No.1008 deleted successfully.");
            else
                System.out.println("\nStudent with Roll No.1008 not found.");
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
