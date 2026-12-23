/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentrecordsystem;

/**
 *
 * @author yahyah
 */
public class PolymorphismDemo {

    public static void main(String[] args) {

        Person p1 = new Student("Sifaat", 21, 12,
                "Computer Engineering", 85);

        Person p2 = new Teacher("Ahmed", 35,
                "Programming", 101);

        System.out.println("STUDENT INFORMATION");
        p1.displayInfo();

        System.out.println("\nTEACHER INFORMATION");
        p2.displayInfo();
    }
}