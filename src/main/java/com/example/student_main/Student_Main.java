package com.example.student_main;

import com.example.student_main.roster.Student_Roster;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Student_Main {

    public static void main(String[] args) {
        SpringApplication.run(Student_Main.class, args);


        String[] students = {"1,John,Smith,John1989@gmail.com,20,88,79,59", "2,Suzan,Erickson,Erickson_1990@gmailcom,19,91,72,85", "3,Jack,Napoli,The_lawyer99yahoo.com,19,85,84,87", "4,Erin,Black,Erin.black@comcast.net,22,91,98,82", "5,Justin,Pearson,jpea160@wgu.edu,34,99,100,98"};
        Student_Roster studentRoster = new Student_Roster();
        for (String studentData : students) {

            String[] parts = studentData.split(",");
            String studentId = parts[0];
            String firstName = parts[1];
            String lastName = parts[2];
            String email = parts[3];
            int age = Integer.parseInt(parts[4]);
            int grade1 = Integer.parseInt(parts[5]);
            int grade2 = Integer.parseInt(parts[6]);
            int grade3 = Integer.parseInt(parts[7]);

            studentRoster.add(studentId, firstName, lastName, email, age, grade1, grade2, grade3);
        }
        studentRoster.print_all();
        studentRoster.print_invalid_emails();
        for (String studentData : students) {
            String[] parts = studentData.split(",");
            String studentId = parts[0];
            studentRoster.print_average_grade(studentId);
        }
        studentRoster.remove("3");
        studentRoster.remove("3");
    }

}