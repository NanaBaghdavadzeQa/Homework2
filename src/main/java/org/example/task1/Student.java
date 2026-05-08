package org.example.task1;

public class Student extends Person{
    String courseName;

    public void printStudentInfo(){
        System.out.println("My name is " + name + ", I am " + age + " and my course name is " + courseName);
    }
}
