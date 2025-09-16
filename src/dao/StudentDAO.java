package dao;

import model.Student;
import java.sql.*;
import java.util.*;

public class StudentDAO {
    public void addStudent(Student student) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO students(name, year) VALUES(?, ?)")) {
            ps.setString(1, student.getName());
            ps.setInt(2, student.getYear());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM students")) {
            while (rs.next()) {
                list.add(new Student(rs.getInt("student_id"), rs.getString("name"), rs.getInt("year")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
