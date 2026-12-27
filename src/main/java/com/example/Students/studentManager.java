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

    public student findStudent(int studentId) {
        int start = 0;
        int end = this.stud.size() - 1;

        while(start <= end) {
            int mid = start + end / 2;

            if(this.stud.get(mid).getStudentId() == studentId) {
                return this.stud.get(mid);
            }

            if(studentId > this.stud.get(mid).getStudentId()) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }
        return null;
    }

    public double totalGrade(int studentId) {
        student found = this.findStudent(studentId);

        return found.getMathGrade() + found.getEnglishGrade() + found.getScienceGrade() + found.getMapehGrade();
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
        System.out.println(this.file.columnName().get(0) + " | " + this.file.columnName().get(1) + " | " + this.file.columnName().get(2) + " | " + this.file.columnName().get(3) + " | " +this.file.columnName().get(4) + " | " + this.file.columnName().get(5) + " | " + this.file.columnName().get(6) + " | AVERAGE |");
        
        for(student studs: this.stud) {
            System.out.println(studs + " | " + this.calculateAvg(studs.getStudentId()));
        }
    }

    public void search(int studentId) {

        System.out.println(this.file.columnName().get(0) + " | " + this.file.columnName().get(1) + " | " + this.file.columnName().get(2) + " | " + this.file.columnName().get(3) + " | " +this.file.columnName().get(4) + " | " + this.file.columnName().get(5) + " | " + this.file.columnName().get(6) + " | ");

        student found = this.findStudent(studentId);

        if(found != null) {
            System.out.println("Firstname: " + found.getFirstName());
            System.out.println("Lastname: " + found.getLastName());
            System.out.println("Math: " + found.getMathGrade());
            System.out.println("English: " + found.getEnglishGrade());
            System.out.println("Science: " + found.getScienceGrade());
            System.out.println("Mapeh: " + found.getMapehGrade());
        }
    }

    public void updateStudent(int studentId, String[] modify) {
        
        student found = this.findStudent(studentId);

        if(found != null) {
            if (modify[0].equals("firstname")) {
                found.setFirstName(modify[1]);
            } else if (modify[0].equals("lastname")) {
                found.setLastName(modify[1]);
            } else if (modify[0].equals("math")) {
                found.setMathGrade(Double.valueOf(modify[1]));
            } else if (modify[0].equals("english")) {
                found.setEnglishGrade(Double.valueOf(modify[1]));
            } else if (modify[0].equals("science")) {
                found.setScienceGrade(Double.valueOf(modify[1]));
            } else if (modify[0].equals("mapeh")) {
                found.setMapehGrade(Double.valueOf(modify[1]));
            }
        }
    }

    public void delete(int studentId) {
        int studentNumber = 1001;

        student found = this.findStudent(studentId);

        if(found != null) {
            this.stud.remove(found);
            System.out.println("Student successfully deleted!\n");
        }

        for(student student : this.stud) {
            student.setStudentId(studentNumber);
            studentNumber++;
        }
    }

    public Double calculateAvg(int studentId) {

        student found = this.findStudent(studentId);

        if(found != null) {
            return this.totalGrade(studentId) / 4;
        }
        return null;
    }

    public int save() {
        this.file.updateStudentCSV();
        return this.stud.size();
    }
}
