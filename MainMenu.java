/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentrecordsystem;

import java.util.Scanner;

public class MainMenu {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        manager.loadRecords();

        int choice;

        do {
            System.out.println("\n===== STUDENT RECORD SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Save Records");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(input.nextLine());

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter Name: ");
                        String name = input.nextLine();

                        System.out.print("Enter Age: ");
                        int age = Integer.parseInt(input.nextLine());

                        System.out.print("Enter Roll Number: ");
                        int roll = Integer.parseInt(input.nextLine());

                        System.out.print("Enter Course: ");
                        String course = input.nextLine();

                        System.out.print("Enter Marks: ");
                        double marks = Double.parseDouble(input.nextLine());

                        Student s = new Student(name, age, roll, course, marks);
                        manager.addStudent(s);

                    } catch (InvalidStudentException e) {
                        System.out.println(e.getMessage());
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid Input!");
                    }
                    break;

                case 2:
                    manager.displayStudents();
                    break;

                case 3:
                    System.out.print("Enter Roll Number: ");
                    int searchRoll = Integer.parseInt(input.nextLine());

                    Student found = manager.searchStudent(searchRoll);

                    if (found != null) {
                        found.displayInfo();
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter Roll Number: ");
                    int updateRoll = Integer.parseInt(input.nextLine());

                    System.out.print("Enter New Marks: ");
                    double newMarks = Double.parseDouble(input.nextLine());

                    if (manager.updateStudent(updateRoll, newMarks)) {
                        System.out.println("Marks Updated!");
                    } else {
                        System.out.println("Student Not Found or Invalid Marks!");
                    }
                    break;

                case 5:
                    System.out.print("Enter Roll Number: ");
                    int deleteRoll = Integer.parseInt(input.nextLine());

                    if (manager.deleteStudent(deleteRoll)) {
                        System.out.println("Student Deleted!");
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 6:
                    manager.saveRecords();
                    break;

                case 7:
                    manager.saveRecords();
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 7);

        input.close();
    }
}