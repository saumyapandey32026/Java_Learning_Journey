package com.practice;
import java.util.Scanner;

public class Problems {
    public static void main(String[] args) {
        // write your code here
        Scanner pr = new Scanner(System.in);

        // Question1.
//        System.out.println("enter you 1st number : ");
//        float n1 = pr.nextFloat();
//        System.out.println("enter you 2nd number : ");
//        float n2 = pr.nextFloat();
//        System.out.println("enter you 3rd number : ");
//        float n3 = pr.nextFloat();


//        System.out.println("1st num " + n1 + " 2nd num " +  n2 + " 3rd num " + n3);

        // Question2.
//        System.out.println("enter your 1st number : ");
//        float m1 = pr.nextFloat();
//        System.out.println("enter your 2nd number : ");
//        float m2 = pr.nextFloat();
//        System.out.println("enter your 3rd number : ");
//        float m3 = pr.nextFloat();
//
//        float sum = m1+m2+m3;
//        System.out.println(sum/30);

        // Question3.
        System.out.println("What is your name?");
//        pr.nextLine();
        String name = pr.nextLine();
        System.out.println("GOOD MORNING " + name);

        // Question4.
        System.out.println("Kilometers to Meters : ");
        System.out.println("enter weight in kgs : ");
        float wt = pr.nextFloat();
        float gr = wt * 1000;
        System.out.println("weight in grams = " + gr + "grams");

        //Question5.
        System.out.println("enter your number : ");
        Scanner pr2 = new Scanner(System.in);
        System.out.println(pr2.hasNextInt());













    }
}