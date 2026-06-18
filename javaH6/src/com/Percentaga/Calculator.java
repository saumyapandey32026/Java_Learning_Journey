package com.Percentaga;
import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        // write your code here
        Scanner marks = new Scanner(System.in);

        System.out.println("Student's marks in different subjects :-");
        System.out.println("enter your Mathematics marks : ");
        int m = marks.nextInt();
        System.out.println("enter your Science marks : ");
        int p = marks.nextInt();
        System.out.println("enter your Hindi marks : ");
        int c = marks.nextInt();
        System.out.println("enter your S.St. marks : ");
        int b = marks.nextInt();
        System.out.println("enter your English marks : ");
        int e = marks.nextInt();
        System.out.println("enter your Art marks : ");
        int a = marks.nextInt();

//        int sum = m+p+c+b+e+a;
//        double per = sum/6;
//        or
//        float per = sum/6;           92.0 aayega, 92.3333 nhi aayega, int devision is the resion
//        float per = sum/6.0;   error dega

//        double sum = m+p+c+b+e+a;       ye ek tarika hai
//        double per = sum/6;
        int sum = m+p+c+b+e+a;          // ye bhi ek tarika hai
        double per = sum/6.0;
        System.out.println("your percentage is : " + per + "%");






    }
}