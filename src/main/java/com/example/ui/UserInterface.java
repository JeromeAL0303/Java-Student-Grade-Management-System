package com.example.ui;

import java.util.Scanner;

import com.example.Students.studentManager;

public class UserInterface {
    private Scanner scan;
    private studentManager manager;
    
    public UserInterface(Scanner scan, studentManager manager) {
        this.scan = scan;
        this.manager = manager;
    }

    public void start() {
        main:
        while (true) { 
            System.out.println("================================");
            System.out.println("STUDENT GRADE MANAGEMENT");
            System.out.println("================================");
            System.out.println("1. Add Student\n" + //
                                "2. View All Students\n" + //
                                "3. Search Student\n" + //
                                "4. Update Student\n" + //
                                "5. Delete Student\n" + //
                                "6. Calculate Student Average\n" + //
                                "7. Save Records\n" + //
                                "8. Exit");
            System.out.print("Enter choice: ");
            int command = Integer.valueOf(this.scan.nextLine());

            switch(command) {
                case 1: {
                    System.out.println("===== ADD STUDENT =====");
                    System.out.print("Enter Student ID: ");
                    int studentId = Integer.valueOf(this.scan.nextLine());

                    System.out.print("Enter First Name: ");
                    String firstName = this.scan.nextLine();

                    System.out.print("Enter Last Name: ");
                    String lastName = this.scan.nextLine();

                    System.out.println("");
                    System.out.print("Enter Math Grade: ");
                    double math = Double.valueOf(this.scan.nextLine());

                    System.out.print("Enter Science Grade: ");
                    double science = Double.valueOf(this.scan.nextLine());

                    System.out.print("Enter English Grade: ");
                    double english = Double.valueOf(this.scan.nextLine());

                    System.out.print("Enter Mapeh Grade: ");
                    double mapeh = Double.valueOf(this.scan.nextLine());

                    this.manager.add(studentId, firstName, lastName, math, science, english, mapeh);
                    break;
                }
                case 2: {
                    System.out.println("===== SEARCH STUDENT =====");
                    System.out.print("Enter Student ID: ");
                    int studentId = Integer.valueOf(this.scan.nextLine());

                    this.manager.search(studentId);
                    break;
                }
                case 3: {
                    System.out.println("===== DELETE STUDENT =====");
                    System.out.print("Enter Student ID: ");
                    int studentId = Integer.valueOf(this.scan.nextLine());

                    if (this.manager.findStudent(studentId) != null) {
                        System.out.println("Student found!");
                        System.out.println("Name: " + this.manager.findStudent(studentId).getFirstName() + " " + this.manager.findStudent(studentId).getLastName() + "\n");                        
                        
                        this.manager.delete(studentId);
                    }
                    break;
                }
            }
        }
    }
}
