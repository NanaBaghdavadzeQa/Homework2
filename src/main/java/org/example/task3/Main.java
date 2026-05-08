package org.example.task3;

public class Main {
    public static void main(String[] args) {
        int [] studentScore = {40, 50, 60, 70, 75, 80, 85, 90, 100};
        for(int i = 0; i < studentScore.length; i++){
            if (studentScore[i] > 75){
                System.out.println(studentScore[i]);

            }
        }

    }

}
