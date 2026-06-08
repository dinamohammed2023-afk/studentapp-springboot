package com.dina.studentapp;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private List<Student> students = new ArrayList<>();

    public StudentService() {

        students.add(new Student(1, "Dina", 85));
        students.add(new Student(2, "Ali", 70));
        students.add(new Student(3, "Sara", 45));
    }

    public List<Student> getAllStudents() {
        return students;
    }

    public Student addStudent(Student student) {
        students.add(student);
        return student;
    }

    public Student findStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }
        return null;
    }

    public String deleteStudent(int id) {

        Student student = findStudent(id);

        if (student != null) {
            students.remove(student);
            return "Student Deleted";
        }

        return "Student Not Found";
    }

    public Student updateStudent(int id, Student newStudent) {

        Student student = findStudent(id);

        if (student != null) {
            student.setName(newStudent.getName());
            student.setMarks(newStudent.getMarks());
        }

        return student;
    }
}