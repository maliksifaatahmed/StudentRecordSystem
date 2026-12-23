/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentrecordsystem;

/**
 *
 * @author yahyah
 */

public class Teacher extends Person {

    private String subject;
    private int teacherId;

    public Teacher(String name, int age,
                   String subject, int teacherId) {

        super(name, age);

        this.subject = subject;
        this.teacherId = teacherId;
    }

    public String getSubject() {
        return subject;
    }

    public int getTeacherId() {
        return teacherId;
    }

    @Override
    public void displayInfo() {
        System.out.println("Teacher Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Subject: " + subject);
        System.out.println("Teacher ID: " + teacherId);
    }
}
