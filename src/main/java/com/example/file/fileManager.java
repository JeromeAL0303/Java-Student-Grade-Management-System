package com.example.file;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import com.example.Students.student;
public class fileManager {
    private Path folder;
    private Path student;

    private ArrayList<student> stud;
    private ArrayList<String> columnName;

    public fileManager(ArrayList<student> stud) {
        this.stud = stud;
        this.columnName = new ArrayList<>();
        
        this.createStudentCSV();
    }

    public void createFolder() throws IOException {
        this.folder = Path.of("data");
        Files.createDirectories(this.folder);
    }

    public void createStudentCSV() {    
        try {
            this.createFolder();
            this.student = this.folder.resolve("student.csv");

            if(! Files.exists(this.student)) {
                Files.writeString(this.student, "studentId,firstName,lastName,math,english,science,mapeh", StandardOpenOption.CREATE);
            }

            try(Scanner scan = new Scanner(this.student)) {
                
                String column = scan.nextLine();

                String[] columnNames = column.split(",");

                this.columnName.addAll(Arrays.asList(columnNames));
            }


        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public void readStudentCSV() {
        try(Scanner scan = new Scanner(this.student)) {
            this.stud.clear();

            scan.nextLine();

            while(scan.hasNextLine()) {
                String[] students = scan.nextLine().split(",");

                this.stud.add(new student(Integer.valueOf(students[0]), students[1], students[2], Double.valueOf(students[3]), Double.valueOf(students[4]), Double.valueOf(students[5]), Double.valueOf(students[6])));

            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public void updateStudentCSV() {
        try {
            Files.writeString(this.student,"studentId,firstName,lastName,math,english,science,mapeh");

            for(student studs: this.stud) {
                Files.writeString(this.student, studs.getStudentId() + "," + studs.getFirstName() + "," + studs.getLastName() + "," + studs.getMathGrade() + "," + studs.getEnglishGrade() + "," + studs.getScienceGrade() + "," + studs.getMapehGrade(), StandardOpenOption.APPEND);
            }
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    public ArrayList<String> columnName() {
        return this.columnName;
    }
}