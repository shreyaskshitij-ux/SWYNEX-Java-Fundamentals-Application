
package com.swynex.main;

import java.util.List;
import java.util.Scanner;

import com.swynex.model.Student;
import com.swynex.service.StudentService;
import com.swynex.exception.StudentNotFoundException;

public class main 
	{
    static Scanner scanner = new Scanner(System.in);
    static StudentService studentService = new StudentService();
    public static void main(String[] args) 
     {
        boolean running = true;
        while (running) 
        {
            System.out.println("+++++++STUDENT MANAGEMENT SYSTEM +++++++");
            System.out.println("1)Add Student");
            System.out.println("2)View All Students");
            System.out.println("3)Search Student");
            System.out.println("4)Update Student");
            System.out.println("5)Delete Student");
            System.out.println("6)Exit");

            int choice = readInt("Enter your choice:");

            switch (choice) 
            {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    updateStudent();
                    break;

                case 5:
                    deleteStudent();
                    break;

                case 6:
                    running = false;
                    System.out.println("Thank you for using Student Management System!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }

        scanner.close();
    }

    public static void addStudent() {

        System.out.println("++++++++ Add Student+++++++ ");

        int id = readInt("Enter Student ID:");
        String name = readText("Enter Student Name:");
        int age = readInt("Enter Student Age:");
        String course = readText("Enter Course:");
        double marks = readDouble("Enter Marks:");

        Student student = new Student(id, name, age, course, marks);

        try 
        {
            studentService.addStudent(student);

        }
        catch (IllegalArgumentException e)
        {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void viewStudents() 
    {
        System.out.println("\n--- Student Records ---");

        List<Student> students = studentService.getAllStudents();

        if (students.isEmpty()) 
        {
            System.out.println("No student records found.");
        }
        else 
        {
            for (Student student : students)
            {
                System.out.println("++++++++++++++++++++++");
                System.out.println(student);
            }
        }
    }

    
    public static void searchStudent() 
    {

        System.out.println("\n++++ Search Student +++++");

        int id = readInt("Enter Student ID: ");

        try 
        {
            Student student = studentService.findStudentById(id);
            System.out.println(student);

        } 
        catch (StudentNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    
    public static void updateStudent()
    {

        System.out.println("\n+++++ Update Student +++++");

        int id = readInt("Enter Student ID:");

        String name = readText("Enter New Name:");
        int age = readInt("Enter New Age:");
        String course = readText("Enter New Course:");
        double marks = readDouble("Enter New Marks:");

        boolean updated = studentService.updateStudent( id, name, age, course, marks);

        if (updated) 
              {
            System.out.println("Student updated successfully!");
        }
        else 
            {
            System.out.println("Student not found. Update failed.");
        }
    }

   
    public static void deleteStudent() 
    {

        System.out.println("\n**** Delete Student ****");

        int id = readInt("Enter Student ID:");

        boolean deleted = studentService.deleteStudent(id);

        if (deleted) 
        {
            System.out.println("Student deleted successfully!");
        }
        else
        {
            System.out.println("Student not found. Delete failed.");
        }
    }

    
    public static int readInt(String message) 
    {

        while (true)
        {
            try 
            {
                System.out.print(message);
                return Integer.parseInt(scanner.nextLine().trim());

            } 
            catch (NumberFormatException e) 
            {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    
    public static double readDouble(String message)
    {

        while (true) 
        {
            try 
            {
                System.out.print(message);
                return Double.parseDouble(scanner.nextLine().trim());

            } 
            catch (NumberFormatException e) 
            {
                System.out.println("Please enter a valid marks value.");
            }
        }
    }

 
    public static String readText(String message) 
    {

        while (true) 
        {
            System.out.print(message);

            String value = scanner.nextLine().trim();

            if (!value.isEmpty())
            {
                return value;
            }

            System.out.println("Input cannot be empty.");
        }
    }
}
