import java.util.Scanner;

public class MiniProject {
    public static void main(String[] args) {
        // write your code here
        float number_1, number_2;

        Scanner sc = new Scanner(System.in);

        System.out.print("enter number_1 : ");
        number_1 = sc.nextFloat();
        System.out.print("enter number_2 : ");
        number_2 = sc.nextFloat();
        System.out.print("you have entered ");
        System.out.print(number_1);
        System.out.print(" and ");
        System.out.println(number_2);

        String prompt = "enter 1 for addition, 2 for multiplication, 3 for devision";
        System.out.println(prompt);

        System.out.print("enter your input : ");
        int n = sc.nextInt();

        // -> के साथ Multiple Lines लिखने का सही तरीका: आप -> (Arrow) वाले switch में भी एक से ज़्यादा sout या मल्टीपल काम आसानी से कर सकती हैं—बस उसके लिए उन लाइनों को कर्ली ब्रेसेस { } के अंदर बंद करना होता है।
//        switch (n) {
//            case 1 -> {
//                System.out.println("adding these numbers");
//                System.out.print("result is : ");
//                System.out.println(number_1 + number_2);
//            }
//        }

        switch (n){
            case 1:
                System.out.println("adding these numbers");
                System.out.print("result is : ");
                System.out.println(number_1 + number_2);
                break;
            case 2:
                System.out.println("multiplying these numbers");
                System.out.print("result is : ");
                System.out.println(number_1 * number_2);
                break;
            case 3:
                System.out.println("deviding these numbers");
                System.out.print("result is : ");
                System.out.println(number_1 / number_2);
                break;
            default:
                System.out.println("invalid input");
        }




    }
}


