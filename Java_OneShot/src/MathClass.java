import java.util.Random;

public class MathClass {
    public static void main(String[] args) {
        // write your code here
        int n1 = 4;
        int n2 = 8;
        int mx = 6;
        int mn = 2;
        System.out.println(Math.max(n1,n1));
        System.out.println(Math.min(n1,n1));
        System.out.println(Math.sqrt(36));
        System.out.println(Math.abs(-36));
        System.out.println(Math.random());
        System.out.println(Math.random()*(mx-mn)+mn);   // [2,6) i.e. [mn,mx) any no.
        System.out.println((Math.random()*(mx-mn+1))+mn); // [2,6] i.e. [mn,mx] any no.
        System.out.println((int)(Math.random()*(mx-mn+1))+mn);  // [2,6] i.e. [mn,mx] any int no.


        Random num = new Random();
        int randomNum = num.nextInt(mn,mx);
        System.out.println( randomNum);      // b/w [mn,mx) any random number
    }
}





