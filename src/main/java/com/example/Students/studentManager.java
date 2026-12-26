package com.example.Students;

import java.util.ArrayList;

import com.example.file.fileManager;

public class studentManager {
    private ArrayList<student> stud;
    private fileManager file;

    public studentManager(ArrayList<student> stud, fileManager file) {
        this.stud = stud;
        this.file = file;
    }

    public void add(int studentId, String firstName, String lastName, Double math, Double english, Double science, Double mapeh) {
        int studentNumber = 1000;

        if(! this.stud.isEmpty()) {
            studentNumber = this.stud.get(this.stud.size() - 1).getStudentId() + 1;
        } else {
            studentNumber++;
        }
        this.stud.add(new student(studentNumber, firstName, lastName, math, english, science, mapeh));

        if(this.stud.get(this.stud.size() - 1).getStudentId() == studentId) {
            System.out.println("Student successfully added!\n");
            System.out.println("Student ID: " + this.stud.get(this.stud.size() - 1).getStudentId());
            System.out.println("Name: " + this.stud.get(this.stud.size() - 1).getFirstName() + " " + this.stud.get(this.stud.size() - 1).getLastName());
        }
    }

    public void viewAll() {
        System.out.println(this.file.columnName().get(0) + " | " + this.file.columnName().get(1) + " | " + this.file.columnName().get(2) + " | " + this.file.columnName().get(3) + " | " +this.file.columnName().get(4) + " | " + this.file.columnName().get(5) + " | " + this.file.columnName().get(6) + " | ");
        
        for(student studs: this.stud) {
            System.out.println(studs);
        }
    }

    public void search(int studentId) {
        int start = 0;
        int end = this.stud.size() - 1;

        System.out.println(this.file.columnName().get(0) + " | " + this.file.columnName().get(1) + " | " + this.file.columnName().get(2) + " | " + this.file.columnName().get(3) + " | " +this.file.columnName().get(4) + " | " + this.file.columnName().get(5) + " | " + this.file.columnName().get(6) + " | ");

        while(start <= end) {
            int mid = start + end / 2;

            if(this.stud.get(mid).getStudentId() == studentId) {
                System.out.println("Firstname: " + this.stud.get(mid).getFirstName());
                System.out.println("Lastname: " + this.stud.get(mid).getLastName());
                System.out.println("Math: " + this.stud.get(mid).getMathGrade());
                System.out.println("English: " + this.stud.get(mid).getEnglishGrade());
                System.out.println("Science: " + this.stud.get(mid).getScienceGrade());
                System.out.println("Mapeh: " + this.stud.get(mid).getMapehGrade());
            }

            if(studentId > this.stud.get(mid).getStudentId()) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
    }

    public void updateStudent(int studentId, String[] modify) {
        
        int start = 0;
        int end = this.stud.size() - 1;

        while (start <= end) { 
            int mid = start + end / 2;

            if(this.stud.get(mid).getStudentId() == studentId) {
                if (modify[0].equals("firstname")) {
                    this.stud.get(mid).setFirstName(modify[1]);
                } else if (modify[0].equals("lastname")) {
                    this.stud.get(mid).setLastName(modify[1]);
                } else if (modify[0].equals("math")) {
                    this.stud.get(mid).setMathGrade(Double.valueOf(modify[1]));
                } else if (modify[0].equals("english")) {
                    this.stud.get(mid).setEnglishGrade(Double.valueOf(modify[1]));
                } else if (modify[0].equals("science")) {
                    this.stud.get(mid).setScienceGrade(Double.valueOf(modify[1]));
                } else if (modify[0].equals("mapeh")) {
                    this.stud.get(mid).setMapehGrade(Double.valueOf(modify[1]));
                }

            }

            if(studentId > this.stud.get(mid).getStudentId()) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
    }

    public void delete(int studentId) {
        int studentNumber = 1001;

        int start = 0;
        int end = this.stud.size() - 1;

        while(start <= end) {
            int mid = start + end / 2;

            if(this.stud.get(mid).getStudentId() == studentId) {
                this.stud.remove(mid);

                for(student student : this.stud) {
                    student.setStudentId(studentNumber);
                    studentNumber++;
                }
            }

            if (studentId > this.stud.get(mid).getStudentId()) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
    }

    public Double calculateAvg(int studentId) {
        int start = 0;
        int end = this.stud.size() - 1;
        
        while(start <=  end) {
            int mid = start + end / 2;

            if(this.stud.get(mid).getStudentId() == studentId) {
                return (this.stud.get(mid).getMathGrade() + this.stud.get(mid).getEnglishGrade() + this.stud.get(mid).getScienceGrade() + this.stud.get(mid).getMapehGrade()) / 4;
            }

            if(studentId > this.stud.get(mid).getStudentId()) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return null;
    }

    public void save() {
        this.file.updateStudentCSV();
    }
}
