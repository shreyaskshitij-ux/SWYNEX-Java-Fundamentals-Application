
package com.swynex.service;

import java.util.ArrayList;
import java.util.List;

import com.swynex.model.Student;

public class StudentService 
 		{

    
    private List<Student> students = new ArrayList<>();

    
    public void addStudent(Student student) 
        {

        if (findStudentById(student.getStudentId()) != null) 
           {
            throw new IllegalArgumentException("Student ID already exists!");
        }
        students.add(student);
        System.out.println("Student added successfully!");
    }
    public List<Student> getAllStudents() 
    {
        return new ArrayList<>(students);
    }
    public Student findStudentById(int studentId) 
    {
        for (Student student : students) 
        {
            if (student.getStudentId() == studentId) {
                return student;
            }
        }
        return null;
    }

    
    public boolean updateStudent(
            int studentId,
            String name,
            int age,
            String course,
            double marks) {

        Student student = findStudentById(studentId);

        if (student == null) {
            return false;
        }

        student.setName(name);
        student.setAge(age);
        student.setCourse(course);
        student.setMarks(marks);

        return true;
    }
    public boolean deleteStudent(int studentId) {

        Student student = findStudentById(studentId);

        if (student == null) {
            return false;
        }

        students.remove(student);

        return true;
    }
}

