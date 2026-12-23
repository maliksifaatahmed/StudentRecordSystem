/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentrecordsystem;

/**
 *
 * @author yahyah
 */

public class Grade {

    private int rollNo;
    private double marks;

    public Grade(int rollNo, double marks) {
        this.rollNo = rollNo;
        this.marks = marks;
    }

    public int getRollNo() {
        return rollNo;
    }

    public double getMarks() {
        return marks;
    }

    public String calculateGrade() {

        if (marks >= 88) {
            return "A";
        } 
        else if (marks >= 70) {
            return "B";
        } 
        else if (marks >= 0) {
            return "C";
        } 
        else {
            return "Invalid Marks";
        }
    }

    public void displayGrade() {
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + calculateGrade());
    }
}

