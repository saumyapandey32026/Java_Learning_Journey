import java.util.Scanner;

public class Loops {
    public static void main(String[] args) {
        // write your code here
        Scanner sc = new Scanner(System.in);

        // while loop
        // Syntax: while (condition) { code }
//        System.out.println("enter count : ");
//        int count = sc.nextInt();
//        while (count > 0) {
//            System.out.println(count);
//            count--;
//        }

        // do-while loop
        // Syntax: do { code } while (condition);
//        int num = 10;
//        do {
//            System.out.println("Runs at least once: " + num);
//            num++;
//        } while (num < 5);

        // for loop
        for(int i = 0; i<5; i++){
            System.out.println(i);
        }

        // break
        for(int i = 0; i<5; i++){
            if(i==2){
                break;
            }
            System.out.println(i);
        }

        // continue
        for(int i = 0; i<5; i++){
            if(i==2){
                continue;
            }
            System.out.println(i);
        }









    }
}


