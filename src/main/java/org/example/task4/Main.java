package org.example.task4;

public class Main {
    public static void main(String[] args) {

        Child_abst object1 = new Child_abst();
        object1.printCountry();
        object1.printCity();
        object1.printAddress();
        object1.printfirstName("Nana");
        object1.printlastName("Baghdavadze");
        object1.birthDay = 16;
        object1.birthMonth = "July";
        object1.setBirthYear(1982);

        System.out.println("My birth date is " + object1.birthDay + " and my birth month is " + object1.birthMonth);





    }
}
