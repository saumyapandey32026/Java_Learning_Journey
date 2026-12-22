public class Try_Catch {
    public static void main(String[] args) {
        // write your code here

        String [] name = {"ram", "riya", "saumya", "saniya", "maya"};

        // ye code cute print nhi karega, error aa jayega yha
//        System.out.println(name[7]);
//        System.out.println("cute");

        // isliye use try-catch
        try{
            System.out.println(name[7]);  // if name[3] likhte to saniya and cute output mil jata without any issue
        }
        catch (Exception e){
            System.out.println(e);
        }
        System.out.println("cute");

    }
}


