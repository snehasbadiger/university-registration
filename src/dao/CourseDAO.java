package dao;

import model.Course;
import java.sql.*;
import java.util.*;

public class CourseDAO {
    public void addCourse(Course course) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO courses(title, credits) VALUES(?, ?)")) {
            ps.setString(1, course.getTitle());
            ps.setInt(2, course.getCredits());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Course> getAllCourses() {
        List<Course> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM courses")) {
            while (rs.next()) {
                list.add(new Course(rs.getInt("course_id"), rs.getString("title"), rs.getInt("credits")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
