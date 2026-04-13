import entity.Course;
import entity.Student;
import service.CourseService;
import service.EnrollmentService;
import service.StudentService;

public class Main {
    public static void main(String[] args) {

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

        Student s1 = new Student("aditya", "tambe", "aditya@eg.com", "a1");
        Student s2 = new Student("aair", "khan", "aditya@eg.com", "b1");

        //s2.setActive(false);
        studentService.addStudent(s1);
        studentService.addStudent(s2);

        Course c1 = new Course("BELC18","Java-FUndamentals",6);
        Course c2 = new Course("KEIC18","Python-FUndamentals",8);

        //c2.setActive(false);
        courseService.addCourse(c1);
        courseService.addCourse(c2);

        enrollmentService.enrollStudentToCourse(1,2);
        enrollmentService.enrollStudentToCourse(2,2);

        System.out.println(enrollmentService.getEnrollmentList());

    }
}
