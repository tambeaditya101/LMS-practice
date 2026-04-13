package service;

import entity.Course;
import exception.CourseNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class CourseService {

    private List<Course> courseList = new ArrayList<>();

    public  CourseService() {}

    public void addCourse(Course course) {
        courseList.add(course);
    }
    public List<Course> getCourseList() {
        return courseList;
    }
    public void deleteCourse(int courseId) {
        for(int i = 0; i < courseList.size(); i++){
            if(courseList.get(i).getId() == courseId){
                courseList.remove(i);
                return;
            }
        }
        throw new CourseNotFoundException("Course not found with id: " + courseId);
    }
    public Course updateCourse(int courseId,Course updatedCourse) {
        for(int i = 0; i < courseList.size(); i++){
            if(courseList.get(i).getId() == courseId){
                courseList.set(i, updatedCourse);
                return courseList.get(i);
            }
        }
        throw new CourseNotFoundException("Course not found with id: " + courseId);

    }

    public boolean courseExist(int courseId) {
        for (int i = 0; i < courseList.size(); i++) {
            if (courseList.get(i).getId() == courseId) {
                return true;
            }
        }
        return false;
    }

    public Course getCourseById(int id) {
        for(Course course:  courseList ){
            if(course.getId() == id){
                return course;
            }
        }
        return null;
    }
}
