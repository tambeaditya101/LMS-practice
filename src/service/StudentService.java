package service;

import entity.Student;
import exception.StudentNotFoundException;

import java.util.ArrayList;
import java.util.List;

public class StudentService {

    private List<Student> studentList = new ArrayList<>();

    public StudentService() {};

    public void addStudent(Student student) {
        studentList.add(student);
    }
    public int getStudentsCount() {
        return studentList.size();
    }
    public List<Student> getStudentList() {
        return studentList;
    }

    public void removeStudent(int id) {
        boolean removed = studentList.removeIf(s -> s.getId() == id );
        if (!removed) {
            throw new StudentNotFoundException("Student not found with id: " + id);
        }
    }

    public void updateStudent(int id, Student updatedStudent) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == id) {
                studentList.set(i, updatedStudent);
                return;
            }
        }
        throw new StudentNotFoundException("Student not found with id: " + id);
    }

    public boolean studentExist(int id) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getId() == id) {
                return true;
            }
        }
        return false;
    }

    public Student getStudentById(int id){
        for(Student student : studentList){
            if(student.getId() == id){
                return student;
            }
        }
        return null;
    }
}
