package org.example.task6;

public class Main {
    public static void main(String[] args) {

        Main object1 = new Main();
        object1.myHomework(new int[]{5, 10, 15, 20, 25});
        object1.myHomework(new String[]{"I love software testing", "I love automation testing"});

    }




    void myHomework (int array[]){
        for(int i = 0; i < array.length; i++){
            System.out.println(array[i]);
        }

    }

    void myHomework (String array[]){
        for(int j = 0; j < array.length; j++){
            System.out.println(array[j]);
        }

    }
}
