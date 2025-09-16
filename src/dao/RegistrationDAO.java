package dao;

import model.Student;
import model.Course;
import java.sql.*;
import java.util.*;

public class RegistrationDAO {
    public void registerStudent(int studentId, int courseId) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO registrations(student_id, course_id) VALUES(?, ?)")) {
            ps.setInt(1, studentId);
            ps.setInt(2, courseId);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Map<Student, List<Course>> getAllRegistrations() {
        Map<Student, List<Course>> map = new HashMap<>();
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT s.student_id, s.name, s.year, c.course_id, c.title, c.credits " +
                     "FROM students s JOIN registrations r ON s.student_id=r.student_id " +
                     "JOIN courses c ON r.course_id=c.course_id")) {
            while (rs.next()) {
                Student s = new Student(rs.getInt("student_id"), rs.getString("name"), rs.getInt("year"));
                Course c = new Course(rs.getInt("course_id"), rs.getString("title"), rs.getInt("credits"));
                map.computeIfAbsent(s, k -> new ArrayList<>()).add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return map;
    }
}
