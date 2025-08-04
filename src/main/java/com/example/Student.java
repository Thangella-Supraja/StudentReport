package com.example;
import java.util.Scanner;
public class Student {
    public static void main(String[] args) {
        int sum = 0, score = 0, sub = 0;
        boolean allPass = true;
        Scanner s = new Scanner(System.in);

        for (int i = 1; i <= 5; i++) {

            System.out.println("Enter your score");
            score = s.nextInt();
            if (score >= 35) {


            } else {
                System.out.println("FAIL");
                allPass = false;
            }
            sub++;
            sum=sum+score;
        }
        System.out.println("Number of subjects you attended : " + sub);
        System.out.println("Your score: " + sum);

        if( (sub>=5)&&  allPass && (sum>=175)){
            System.out.println(" YOUR PASS");
        }else{
            System.out.println(" YOUR FAIL");
        }
    }
}


