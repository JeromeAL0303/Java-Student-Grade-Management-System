package com.example.Students;

public class student {
    private int studentId;
    private String firstName;
    private String lastName;
    private double mathGrade;
    private double englishGrade;
    private double scienceGrade;
    private double mapehGrade;

    public student(int studentId, String firstName, String lastName, double math, double english, double science, double mapeh) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.mathGrade = math;
        this.englishGrade = english;
        this.scienceGrade = science;
        this.mapehGrade = mapeh;
    }

    public int getStudentId() {
        return this.studentId;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public double getMathGrade() {
        return this.mathGrade;
    }

    public double getEnglishGrade() {
        return this.englishGrade;
    }

    public double getScienceGrade() {
        return this.scienceGrade;
    }

    public double getMapehGrade() {
        return this.mapehGrade;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setMathGrade(double math) {
        this.mathGrade = math;
    }

    public void setEnglishGrade(double english) {
        this.englishGrade = english;
    }

    public void setScienceGrade(double science) {
        this.scienceGrade = science;
    }

    public void setMapehGrade(double mapeh) {
        this.mapehGrade = mapeh;
    }

    @Override
    public String toString() {
        return this.studentId + " | " + this.firstName + " | " + this.lastName + " | " + this.mathGrade + " | " + this.englishGrade + " | " + this.scienceGrade + " | " + this.mapehGrade;
    }
}
