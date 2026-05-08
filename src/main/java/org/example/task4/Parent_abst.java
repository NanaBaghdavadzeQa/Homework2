package org.example.task4;

public abstract class Parent_abst {
    public abstract void printCountry();
    public abstract void printCity();
    public abstract void printAddress();

    public void printfirstName(String name){
        System.out.println("My name is " + name);
    }
    public void printlastName(String lastName){
        System.out.println("My last name is " + lastName);
    }

}
