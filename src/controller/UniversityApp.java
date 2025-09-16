package controller;

import model.Student;
import model.Course;
import service.UniversityService;

import java.util.Scanner;

public class UniversityApp {
    public static void main(String[] args) {
        UniversityService service = new UniversityService();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. Register Student for Course");
            System.out.println("4. View All Students with Registered Courses");
            System.out.println("5. Search Courses by Min Credits");
            System.out.println("6. Get Students in a Course");
            System.out.println("7. Sort Students by Year and Name");
            System.out.println("8. Calculate Total Credits Per Student");
            System.out.println("9. Exit");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String n = sc.nextLine();
                    System.out.print("Enter year: ");
                    int y = sc.nextInt();
                    service.addStudent(new Student(n, y));
                    break;
                case 2:
                    System.out.print("Enter course title: ");
                    String t = sc.nextLine();
                    System.out.print("Enter credits: ");
                    int c = sc.nextInt();
                    service.addCourse(new Course(t, c));
                    break;
                case 3:
                    System.out.print("Enter student id: ");
                    int sid = sc.nextInt();
                    System.out.print("Enter course id: ");
                    int cid = sc.nextInt();
                    service.registerStudent(sid, cid);
                    break;
                case 4:
                    service.viewAllRegistrations();
                    break;
                case 5:
                    System.out.print("Enter minimum credits: ");
                    int mc = sc.nextInt();
                    service.searchCoursesByMinCredits(mc);
                    break;
                case 6:
                    System.out.print("Enter course id: ");
                    int cid2 = sc.nextInt();
                    service.getStudentsByCourse(cid2);
                    break;
                case 7:
                    service.sortStudentsByYearAndName();
                    break;
                case 8:
                    service.calculateTotalCreditsPerStudent();
                    break;
                case 9:
                    System.exit(0);
            }
        }
    }
}
