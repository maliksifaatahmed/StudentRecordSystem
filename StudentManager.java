/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentrecordsystem;

/**
 *
 * @author yahyah
 */


    // Save Student Records
   
import java.util.ArrayList;
import java.io.*;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student student)
            throws InvalidStudentException {

        if (student.getMarks() < 0 || student.getMarks() > 100) {
            throw new InvalidStudentException("Invalid Marks!");
        }

        if (searchStudent(student.getRollNo()) != null) {
            throw new InvalidStudentException("Roll Number Already Exists!");
        }

        students.add(student);
        System.out.println("Student Added Successfully!");
    }

    // Display Students
    public void displayStudents() {

        for (Student s : students) {
            s.displayInfo();
            System.out.println("-------------------");
        }

        if (students.isEmpty()) {
            System.out.println("No Records Found!");
        }
    }
    // Get Students
    public ArrayList<Student> getStudents() {
        return students;
    }
    // Search Student
    public Student searchStudent(int rollNo) {

        for (Student s : students) {
            if (s.getRollNo() == rollNo) {
                return s;
            }
        }

        return null;
    }

    // Delete Student
    public boolean deleteStudent(int rollNo) {

        Student s = searchStudent(rollNo);

        if (s != null) {
            students.remove(s);
            return true;
        }

        return false;
    }

    // Update Student
    public boolean updateStudent(int rollNo, double marks) {

        Student s = searchStudent(rollNo);

        if (s != null && marks >= 0 && marks <= 100) {
            s.setMarks(marks);
            return true;
        }

        return false;
    }

    // Save Records
    public void saveRecords() {

        try {
            ObjectOutputStream out = new ObjectOutputStream(
                new FileOutputStream("student_records.dat")
            );

            out.writeObject(students);
            out.close();

            System.out.println("Records Saved Successfully!");

        } catch (IOException e) {
            System.out.println("Saving Error: " + e.getMessage());
        }
    }

    // Load Records
    public void loadRecords() {

        File file = new File("student_records.dat");

        if (!file.exists()) {
            return;
        }

        try {
            ObjectInputStream in = new ObjectInputStream(
                new FileInputStream(file)
            );

            students = (ArrayList<Student>) in.readObject();
            in.close();

            System.out.println("Records Loaded Successfully!");

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Loading Error: " + e.getMessage());
        }
    }
}
