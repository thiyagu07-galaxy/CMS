import java.sql.*;
import java.util.*;

public class StudentDAO {

    Connection con = DBConnection.getConnection();

    // ADD
    public void addStudent(Student s) {
        Connection con = DBConnection.getConnection();

if (con == null) {
    System.out.println("Database not connected. Check credentials.");
    return;
}

        try {
            String sql = "INSERT INTO student(name, dept, age) VALUES (?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setString(2, s.getDept());
            ps.setInt(3, s.getAge());

            ps.executeUpdate();

            System.out.println("Student Added!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // VIEW ALL
    public List<Student> getAllStudents() {

        List<Student> list = new ArrayList<>();

        try {
            String sql = "SELECT * FROM student";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("dept"),
                    rs.getInt("age")
                ));
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        return list;
    }

    // SEARCH
    public Student getById(int id) {

        try {
            String sql = "SELECT * FROM student WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Student(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("dept"),
                    rs.getInt("age")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }

        return null;
    }

    // UPDATE
    public void updateStudent(Student s) {

        try {
            String sql = "UPDATE student SET name=?, dept=?, age=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, s.getName());
            ps.setString(2, s.getDept());
            ps.setInt(3, s.getAge());
            ps.setInt(4, s.getId());

            ps.executeUpdate();

            System.out.println("Updated!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DELETE
    public void deleteStudent(int id) {

        try {
            String sql = "DELETE FROM student WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ps.executeUpdate();

            System.out.println("Deleted!");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}