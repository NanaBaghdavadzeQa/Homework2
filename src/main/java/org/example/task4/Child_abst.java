package org.example.task4;

import org.w3c.dom.ls.LSOutput;

public class Child_abst extends Parent_abst{
    @Override
    public void printCountry() {
        System.out.println("My country is Georgia");

    }

    @Override
    public void printCity() {
        System.out.println("My city is Tbilisi");

    }

    @Override
    public void printAddress() {
        System.out.println("My address is Gldani");

    }
    public int birthDay;
    String birthMonth;
    private int birthYear;

    public void setBirthYear(int birthYear){
        System.out.println("My birth year is " + birthYear);
    }
}
