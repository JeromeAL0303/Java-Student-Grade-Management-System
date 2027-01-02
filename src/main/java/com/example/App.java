package com.example;

import java.util.ArrayList;
import java.util.Scanner;

import com.example.Students.student;
import com.example.Students.studentManager;
import com.example.file.fileManager;
import com.example.ui.UserInterface;

public class App 
{
    public static void main( String[] args )
    {
        Scanner scan = new Scanner(System.in);


        ArrayList<student> student = new ArrayList<>();

        fileManager file = new fileManager(student);

        studentManager manager = new studentManager(student, file);

        UserInterface user = new UserInterface(scan, manager);

        user.start();

    }
}
