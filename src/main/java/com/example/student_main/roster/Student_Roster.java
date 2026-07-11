package com.example.student_main.roster;

import com.example.student_main.entity.Student;

import java.util.ArrayList;

public class Student_Roster {

    private ArrayList<Student> studentRoster;

    public Student_Roster() {
        studentRoster = new ArrayList<>();
    }

    public void add(String studentId, String firstName, String lastName, String emailAddress, int age, int grade1, int grade2, int grade3) {
        int[] arrayOfGrades = {grade1, grade2, grade3};
        studentRoster.add(new Student(studentId, firstName, lastName, emailAddress, age, arrayOfGrades));
    }

    public void remove(String studentId) {
        for (int i =0; i < studentRoster.size(); i++) {
            Student student = studentRoster.get(i);
            if (studentId.equals(student.getStudentId())) {
                studentRoster.remove(i);
                return;
            }

        }
        System.out.println("Student not found");
    }

    public void print_all() {
        for (Student student : studentRoster) {
            student.print();
        }
    }

    public void print_average_grade(String studentId) {
        for (Student student : studentRoster) {
            if (studentId.equals(student.getStudentId())) {
                int sum = 0;

                for (int grade : student.getArrayOfGrades()) {
                    sum += grade;
                }

                int average = sum / student.getArrayOfGrades().length;
                System.out.println("Average Grade: " + average);
                return;
            }
        }

        System.out.println("Student not found");
    }

    public void print_invalid_emails() {
        for (Student student : studentRoster) {
            String email = student.getEmail();

            if (!email.contains("@") || !email.contains(".") || email.contains(" ")) {
                System.out.println("Invalid Email: " + email);
            }
        }
    }
}
