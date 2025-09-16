package service;

import model.Student;
import model.Course;
import dao.StudentDAO;
import dao.CourseDAO;
import dao.RegistrationDAO;

import java.util.*;
import java.util.stream.Collectors;

public class UniversityService {
    private StudentDAO studentDAO = new StudentDAO();
    private CourseDAO courseDAO = new CourseDAO();
    private RegistrationDAO registrationDAO = new RegistrationDAO();

    public void addStudent(Student s) {
        studentDAO.addStudent(s);
    }

    public void addCourse(Course c) {
        courseDAO.addCourse(c);
    }

    public void registerStudent(int studentId, int courseId) {
        registrationDAO.registerStudent(studentId, courseId);
    }

    public void viewAllRegistrations() {
        Map<Student, List<Course>> map = registrationDAO.getAllRegistrations();
        map.forEach((s, clist) -> {
            System.out.println(s + " -> " + clist.stream().map(Course::getTitle).collect(Collectors.joining(", ")));
        });
    }

    public void searchCoursesByMinCredits(int minCredits) {
        List<Course> list = courseDAO.getAllCourses();
        list.stream().filter(c -> c.getCredits() >= minCredits).forEach(System.out::println);
    }

    public void getStudentsByCourse(int courseId) {
        Map<Student, List<Course>> map = registrationDAO.getAllRegistrations();
        map.entrySet().stream()
                .filter(e -> e.getValue().stream().anyMatch(c -> c.getCourseId() == courseId))
                .map(Map.Entry::getKey)
                .forEach(System.out::println);
    }

    public void sortStudentsByYearAndName() {
        List<Student> list = studentDAO.getAllStudents();
        list.stream()
                .sorted(Comparator.comparing(Student::getYear).thenComparing(Student::getName))
                .forEach(System.out::println);
    }

    public void calculateTotalCreditsPerStudent() {
        Map<Student, List<Course>> map = registrationDAO.getAllRegistrations();
        map.forEach((s, clist) -> {
            int total = clist.stream().collect(Collectors.summingInt(Course::getCredits));
            System.out.println(s.getName() + " -> " + total + " credits");
        });
    }
}
