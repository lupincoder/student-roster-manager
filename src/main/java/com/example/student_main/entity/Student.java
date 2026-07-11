package com.example.student_main.entity;


import java.util.Arrays;

public class Student {

    private String studentId;
    private String firstName;
    private String lastName;
    private String email;
    private int age;
    private int[] arrayOfGrades = new int[3];

    public Student(String studentId, String firstName, String lastName, String email, int age, int[] arrayOfGrades) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.age = age;
        this.arrayOfGrades = arrayOfGrades;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public int[] getArrayOfGrades() {
        return arrayOfGrades;
    }

    public void setArrayOfGrades(int[] arrayOfGrades) {
        this.arrayOfGrades = arrayOfGrades;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void print() {
        System.out.println(getStudentId()+"\t"+"First Name: "+getFirstName() + "\t" +"Last Name: "+ getLastName()+"\t"+"Age: "+ getAge()+"\t"+"Email: "+ getEmail()+"\t"+"Grades: "+ Arrays.toString(getArrayOfGrades()));
    }
}
