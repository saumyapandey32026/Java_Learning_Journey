package com.company;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // write your code here
//        System.out.println("Taking Input from the user");
        Scanner sam = new Scanner(System.in);
//        System.out.print("enter your number here : ");              // ye bas placeholder hai
//        int a = sac.nextInt();
//        System.out.println("yhi hai 1st number :" + a);
//
//        System.out.print("enter your 2nd number here : ");
//        int b = sac.nextInt();
//        boolean b1 = sac.hasNextInt();
//        System.out.println(b1);
//        System.out.println("ye 2nd no. :" + b);
//
//        int sum = a + b;
//        System.out.println(sum);
//
//        String m = sac.next();           // dekho iske pahle placeholder nhi use kiya maine, no problem ham bina placeholder ke hi number enter kar denge.
//        System.out.println("ye hai String :" + m + " bhale hi na lage dekhne me");
//
//        System.out.print("apna 2nd string dalo bhai : ");
//        // 🔥 BUFFER CLEARING STEP: Yeh bache hue Enter (\n) ko consume kar lega
//        sac.nextLine();
//        String str = sac.nextLine();     // Ab yeh sahi se input lega
//        System.out.println(str);
        System.out.println("your name please : ");
        String a = sam.next();
        System.out.println(a);
        System.out.println("your college name please : ");
        sam.nextLine();
        String b = sam.nextLine();
        System.out.println(b);
        System.out.println( "enter your cgpa :");
        int c = sam.nextInt();
        System.out.println(c);
        System.out.println("enter your marks (in float) out of 100 : ");
        float d = sam.nextFloat();
        System.out.println(d);
        System.out.println("ab ye lo placeholder bhi de diya, ab dalo int/float/string aur ye btayega int hai ki nhi hai?, btw enter please : ");
        boolean dec = sam.hasNextInt();
        System.out.println(dec);

        System.out.println("User Information :- ");
        System.out.println("your name is :" + a);
        System.out.println("your college name is : " + b);
        System.out.println("your cgpa is: " + c);
        System.out.println("your marks : "+d);
        System.out.println("at the end, dec true or false ye bhi jan lo : " + dec);
    }
}






















