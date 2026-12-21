import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        // write your code here
        Scanner vname = new Scanner(System.in);
        System.out.print("Enter input here : ");
        String name = vname.nextLine();
        System.out.println(name);
        System.out.print("enter name2 here : ");
        String name2 = vname.next();
        System.out.println(name2);
        System.out.print("enter your age here : ");
        int age = vname.nextInt();
        System.out.println(age);
    }
}


