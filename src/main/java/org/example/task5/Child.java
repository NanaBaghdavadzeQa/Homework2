package org.example.task5;

public class Child implements Parent1, Parent2, Parent3{
    @Override
    public void printCourseName1() {
        System.out.println("They successfully completed \"Manual Software Testing\" course");

    }

    @Override
    public void printCourseName2() {
        System.out.println("They are currently taking the \"WEB/API Automation Testing\" course");

    }

    @Override
    public void studentFullName1(String fullName) {
        System.out.println("First student's full name is " + fullName);

    }

    @Override
    public void studentFullName2(String fullName) {
        System.out.println("Second student's full name is " + fullName);

    }

    @Override
    public void studentAddress() {
        System.out.println("They live in Tbilisi, Georgia");

    }
}

