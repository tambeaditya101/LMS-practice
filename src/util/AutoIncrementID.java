package util;

public class AutoIncrementID {

    private static int studentId = 1;
    private static int courseId = 1;
    private static int enrollmentId = 1;

    private AutoIncrementID() {
        /* This utility class should not be instantiated */
    }

    public static int generateNextStudentId(){
       return studentId++;
    }

    public static int generateNextCourseId() {return courseId++;}

    public static int generateNextEnrollmentId() {return enrollmentId++;}
}
