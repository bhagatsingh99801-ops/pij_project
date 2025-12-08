package com.example.SMS;

import com.example.SMS.entity.CourseDao;

/**
 * Hello world!
 *
 */





import com.example.SMS.entity.Course_SMS;
import com.example.SMS.entity.StudentDao;
import com.example.SMS.entity.Student_SMS;
import com.example.SMS.entity.UserLogin;

import java.util.List;
import java.util.Scanner;

public class App {

    private static final StudentDao studentDao = new StudentDao();
    private static final CourseDao courseDao = new CourseDao();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        
        boolean loggedIn = false;
        while (!loggedIn) {
        	try
        	{
            loggedIn = UserLogin.login();
        	}
        	catch(Exception e)
        	{
        		
        	}
        }
        while (choice != 9) {
            printMenu();

            String input = sc.nextLine().trim();
            try {
                choice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1: listStudents();break;
                case 2: addStudent(sc);break;
                case 3: deleteStudent(sc);break;
                case 4: findStudentById(sc);break;
                case 5: listCourses();break;
                case 6: addCourse(sc);break;
                case 7: deleteCourse(sc);break;
                case 8: findCourseById(sc);break;
                case 9: System.out.println("👋 Exiting... Goodbye!");break;
                default: System.out.println("❌ Invalid choice. Please try again.");
            }
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Student Management Menu ===");
        System.out.println("1) List all students");
        System.out.println("2) Add new student");
        System.out.println("3) Delete a student by ID");
        System.out.println("4) Find student by ID");
        System.out.println("5) List all courses");
        System.out.println("6) Add new course");
        System.out.println("7) Delete a course by ID");
        System.out.println("8) Find course by ID");
        System.out.println("9) Exit");
        System.out.print("👉 Enter your choice: ");
    }

    // 🔵 Student Methods
    private static void listStudents() {
        List<Student_SMS> students = studentDao.getAllStudents();
        System.out.println("\n=== Students ===");
        if (students.isEmpty()) {
            System.out.println("(No students found)");
        } else {
            students.forEach(System.out::println);
        }
    }

    private static void addStudent(Scanner sc) {
        System.out.println("\n=== Add Student ===");
        System.out.print("Enter student name: ");
        String name = sc.nextLine().trim();

        System.out.print("Enter student email: ");
        String email = sc.nextLine().trim();

        listCourses();
        System.out.print("Enter course ID to enroll this student: ");
        int courseId = Integer.parseInt(sc.nextLine().trim());

        Course_SMS course = courseDao.getCourse(courseId);
        if (course == null) {
            System.out.println("❌ Invalid course ID. Student not added.");
            return;
        }

        Student_SMS student = new Student_SMS();
        student.setName(name);
        student.setEmail(email);
        student.setCourse(course);

        studentDao.addStudent(student);
        System.out.println("✅ Student added successfully!");
    }

    private static void deleteStudent(Scanner sc) {
        System.out.print("\nEnter student ID to delete: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        studentDao.deleteStudent(id);
        System.out.println("✅ Student deleted successfully.");
    }

    private static void findStudentById(Scanner sc) {
        System.out.print("\nEnter student ID to search: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        Student_SMS student = studentDao.getStudent(id);
        if (student != null) {
            System.out.println("\nFound student:\n" + student);
        } else {
            System.out.println("❌ Student not found with ID " + id);
        }
    }

    // 📚 Course Methods
    private static void listCourses() {
        List<Course_SMS> courses = courseDao.getAllCourses();
        System.out.println("\n=== Courses ===");
        if (courses.isEmpty()) {
            System.out.println("(No courses found)");
        } else {
            courses.forEach(c -> System.out.println(c.getId() + ". " + c.getCourseName()));
        }
    }

    private static void addCourse(Scanner sc) {
        System.out.println("\n=== Add Course ===");
        System.out.print("Enter course name: ");
        String courseName = sc.nextLine().trim();

        Course_SMS course = new Course_SMS();
        course.setCourseName(courseName);
        courseDao.addCourse(course);
        System.out.println("✅ Course added successfully.");
    }

    private static void deleteCourse(Scanner sc) {
        System.out.print("\nEnter course ID to delete: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        courseDao.deleteCourse(id);
        System.out.println("✅ Course deleted successfully.");
    }

    private static void findCourseById(Scanner sc) {
        System.out.print("\nEnter course ID to search: ");
        int id = Integer.parseInt(sc.nextLine().trim());
        Course_SMS course = courseDao.getCourse(id);
        if (course != null) {
            System.out.println("\nFound course:\n" + course.getCourseName());
        } else {
            System.out.println("❌ Course not found with ID " + id);
        }
    }
}
