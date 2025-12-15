import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class studentdao {
    Connection con=null;
    Statement stmt=null;
    PreparedStatement ps1=null, ps2=null;
    ResultSet rs=null;

    private static final String url = "jdbc:mysql://localhost:3306/student_db";
    private static final String username = "root";
    private static final String password = "";

    public studentdao() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL 8+
            con = DriverManager.getConnection(url, username, password);

            // Initialize statements
            stmt = con.createStatement();
            ps1 = con.prepareStatement("INSERT INTO employee(name,email,marks) VALUES(?,?,?)");
            ps2 = con.prepareStatement("UPDATE student SET marks=? WHERE id=?");

            System.out.println("Connection and PreparedStatements initialized successfully!");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Connection or PreparedStatement initialization failed!");
        }
    }

    // --- INSERT ---
    public int save(student s) {
        try {
            ps1.setString(1, s.getName());
            ps1.setString(2, s.getEmail());
            ps1.setDouble(3, s.getMarks());

            return ps1.executeUpdate(); // returns 1 if inserted
        } catch (Exception ex) {
            ex.printStackTrace();
            return 0;
        }
    }

    // --- UPDATE ---
    public boolean update(student e2) {
        try {
            ps2.setDouble(1, e2.getMarks());
            ps2.setInt(2, e2.getId());

            return ps2.executeUpdate() > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // --- DELETE ---
    public boolean delete(int id) {
        try {
            String q = "DELETE FROM student WHERE id=" + id;
            int i = stmt.executeUpdate(q);
            return i > 0;
        } catch (Exception ex) {
            ex.printStackTrace();
            return false;
        }
    }

    // --- FIND BY ID ---
    public student findById(int id) {
        try {
            String q = "SELECT * FROM student WHERE id=" + id;
            rs = stmt.executeQuery(q);
            if (rs.next()) {
                return new student(rs.getInt("id"), rs.getString("name"), rs.getString("email"), rs.getDouble("marks`"));
            }
            return null;
        } catch (Exception ex) {
            ex.printStackTrace();
            return null;
        }
    }

    // --- FIND ALL ---
    public List<student> findAll() {
        List<student> stuList = new ArrayList<>();
        try {
            rs = stmt.executeQuery("SELECT * FROM employee");
            while (rs.next()) {
                student e = new student(rs.getInt("id"), rs.getString("name"), rs.getString("email"), rs.getDouble("marks"));
                 stuList.add(e);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return stuList;
    }
}