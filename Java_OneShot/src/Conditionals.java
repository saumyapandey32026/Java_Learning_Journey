import java.util.Scanner;

public class Conditionals {
    public static void main(String[] args) {
        // write your code here
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your age here : ");
        int age = sc.nextInt();
//        if (age>20){
//            System.out.println("you are an adult");
//        } else if (age>5) {
//            System.out.println("you are not a kid");
//        } else {
//            System.out.println("you are a kid");
//        }

        // Switch Statements :-
        switch(age){
            case 12:
                System.out.println("you are 12");
                break;
            case 34:
                System.out.println("you are 34");
                break;
            default:
                System.out.println("you didn't match any of the cases");
        }

        System.out.print("enter day : ");
        int day = sc.nextInt();
        switch (day) {
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3, 4 -> System.out.println("Wednesday or Thursday"); // एक साथ दो वैल्यू
            default -> System.out.println("Invalid day");
        }


        System.out.print("enter marks here : ");
        Integer marks = sc.nextInt(); // ध्यान दें: यहाँ int की जगह Integer लिखा है
        switch (marks) {
            case Integer m when m >= 90 -> System.out.println("Grade A+");
            case Integer m when m >= 75 && m < 90 -> System.out.println("Grade A");
            case Integer m when m >= 33 -> System.out.println("Pass");
            default -> System.out.println("Fail");
        }


    }
}


