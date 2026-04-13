package service;

import entity.Course;
import entity.Enrollment;
import entity.Student;
import exception.CourseNotFoundException;
import exception.StudentNotFoundException;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class EnrollmentService {

    private List<Enrollment> enrollmentList = new ArrayList<>();
    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }
    public void enrollStudentToCourse(int studentId, int courseId) {

        if(!studentService.studentExist(studentId)){
            throw new StudentNotFoundException("Student not found with id: " + studentId);
        }
        if(!studentService.getStudentById(studentId).isActive()){
            throw new RuntimeException("Student with id " + studentId + " is not active");
        }

        if(!courseService.courseExist(courseId)){
            throw new CourseNotFoundException("Course not found with id: " + courseId);
        }
        if(!courseService.getCourseById(courseId).isActive()){
            throw new RuntimeException("Course with id " + courseId + " is not active");
        }

        if(isAlreadyEnrolled(studentId,courseId)){
            throw new RuntimeException("Student with this Course is already enrolled");
        }

        Enrollment enrollment = new Enrollment(studentId,courseId,new Date());
        enrollmentList.add(enrollment);

    }

    public boolean isAlreadyEnrolled( int studentId, int courseId) {
        for (Enrollment enrollment : enrollmentList) {
            if(enrollment.getStudentId() == studentId && enrollment.getCourseId() == courseId){
                return true;
            }
        }
        return false;
    }

    public List<Enrollment> getEnrollmentList() {
        return enrollmentList;
    }

    @Override
    public String toString() {
        return "EnrollmentService{" +
                "enrollmentList=" + enrollmentList +
                '}';
    }
}
