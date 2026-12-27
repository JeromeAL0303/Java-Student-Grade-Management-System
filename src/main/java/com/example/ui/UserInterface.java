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
                    this.add();
                    break;
                }
                case 2: {
                    this.viewAll();
                    break;
                }
                case 3: {
                    this.search();
                    break;
                }
                case 4: {
                    this.update();
                    break;
                }

                case 5: {
                    this.delete();
                    break;
                }
                case 6: {
                    this.average();
                    break;
                }
                case 7: {
                    this.saveRecords();
                    break;
                }
                case 8: {
                    break main;
                }
            }
        }
    }

    public void add() {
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
    }

    public void viewAll() {
        System.out.println("===== STUDENT RECORDS =====\n");

        this.manager.viewAll();
    }

    public void update() {
        System.out.println("===== UPDATE STUDENT =====\n");

        System.out.print("Enter Student ID: ");
        int studentId = Integer.valueOf(this.scan.nextLine());

        if(this.manager.findStudent(studentId) != null) {
            System.out.println("Student found!\n");
            System.out.println("What would you like to update?\n");
            System.out.println("1. First Name\n" + //
                                            "2. Last Name\n" + //
                                            "3. Math Grade\n" + //
                                            "4. English Grade\n" + //
                                            "5. Science Grade\n" + //
                                            "6. Mapeh Grade"); 
            System.out.print("Choose an option: ");
            int choose = Integer.valueOf(this.scan.nextLine());

            String[] modify = new String[2];

            System.out.println("\n");
            switch(choose) {
                            
                case 1: {
                    System.out.println("Current First Name: " + this.manager.findStudent(studentId).getFirstName());
                    System.out.print("Enter New First Name: ");
                                
                    modify[0] = "firstname";
                    modify[1] = this.scan.nextLine();
                    break;
                }

                case 2: {
                    System.out.println("Current Last Name: " + this.manager.findStudent(studentId).getLastName());
                    System.out.print("Enter New Last Name: ");

                    modify[0] = "lastname";
                    modify[1] = this.scan.nextLine();
                    break;
                }

                case 3: {
                    System.out.println("Current Math Grade: " + this.manager.findStudent(studentId).getMathGrade());
                    System.out.print("Enter New Math Grade: ");

                    modify[0] = "math";
                    modify[1] = this.scan.nextLine();
                    break;
                }

                case 4: {
                    System.out.println("Current English Grade: " + this.manager.findStudent(studentId).getEnglishGrade());
                    System.out.print("Enter New English Grade: ");

                    modify[0] = "english";
                    modify[1] = this.scan.nextLine();
                    break;
                }

                case 5: {
                    System.out.println("Current Science Grade: " + this.manager.findStudent(studentId).getScienceGrade());
                    System.out.print("Enter New Science Grade: ");

                    modify[0] = "science";
                    modify[1] = this.scan.nextLine();
                    break;
                }

                case 6: {
                    System.out.println("Current Mapeh Grade: " + this.manager.findStudent(studentId).getMapehGrade());
                    System.out.print("Enter New Mapeh Grade: ");

                    modify[0] = "mapeh";
                    modify[1] = this.scan.nextLine();
                    break;
                }
            }

            this.manager.updateStudent(studentId, modify);

        } else {
            System.out.println("Student not found!");
        }
    }

    public void delete() {
        System.out.println("===== DELETE STUDENT =====");
        System.out.print("Enter Student ID: ");
        int studentId = Integer.valueOf(this.scan.nextLine());

        if (this.manager.findStudent(studentId) != null) {
            System.out.println("Student found!");
            System.out.println("Name: " + this.manager.findStudent(studentId).getFirstName() + " " + this.manager.findStudent(studentId).getLastName() + "\n\n");                        
                        
            System.out.print("Are you sure you want to delete this record? (Y/N): ");
            String confirmation = this.scan.nextLine().toLowerCase();

            if(confirmation.equals("y")) {
                this.manager.delete(studentId);
            };
                        
        } else {
            System.out.println("Student not found!");
        }
    }

    public void average() {
        System.out.println("===== CALCULATE AVERAGE =====\n");

        System.out.print("Enter Student ID: ");
        int studentId = Integer.valueOf(this.scan.nextLine());

        if(this.manager.findStudent(studentId) != null) {
            System.out.println("===== GRADE SUMMARY =====\n");

            System.out.println("Student ID: " + this.manager.findStudent(studentId).getStudentId());
            System.out.println("Student Name: " + this.manager.findStudent(studentId).getFirstName() + " " + this.manager.findStudent(studentId).getLastName() + "\n");

            System.out.println("Math: " + this.manager.findStudent(studentId).getMathGrade());
            System.out.println("English: " + this.manager.findStudent(studentId).getEnglishGrade());
            System.out.println("Science: " + this.manager.findStudent(studentId).getScienceGrade());
            System.out.println("Mapeh: " + this.manager.findStudent(studentId).getMapehGrade() + "\n");

            System.out.println("Total: " + (int) this.manager.totalGrade(studentId));
            System.out.println("Average: " + this.manager.calculateAvg(studentId) + "\n");

            String status = "";
            if(this.manager.calculateAvg(studentId) > 75) {
                status = "PASSED";
            } else {
                status = "FAILED";
            }

                System.out.println("Status: " + status);
        }
    }

    public void search() {
        System.out.println("===== SEARCH STUDENT =====");
        System.out.print("Enter Student ID: ");
        int studentId = Integer.valueOf(this.scan.nextLine());

        this.manager.search(studentId);
    }

    public void saveRecords() {
        System.out.println("===== SAVE RECORDS =====\n");

        System.out.print("Save all student records? (Y/N): ");
        String confirmation = this.scan.nextLine().toLowerCase();

        if(confirmation.equals("y")) {
            System.out.println("Saving student records...");
            System.out.println("Records successfully saved to student.csv");
            System.out.println("Total records saved: " + this.manager.save());
        }
    }

    public void exit() {
        System.out.println("===== EXIT =====\n");
        System.out.print("Are you sure you want to exit? (Y/N): ");
        String confirmation = this.scan.nextLine().toLowerCase();

        if(confirmation.equals("y")) {
            System.out.println("Thank you for using Student Grade Management System!\n");
            System.out.println("Exiting application...");
        }
    }
}
