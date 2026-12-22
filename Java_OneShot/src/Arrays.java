public class Arrays {
    public static void main(String[] args) {
        // write your code here
        int [] marks = {23,32,12,1,43};

        System.out.println("Classical way to iterate an array");
        for(int i = 0; i < marks.length; i++){
            System.out.println(marks[i]);
        }

        marks[3] = 100;
        System.out.println("Modern way, using for-each loop");
        // for each loop
        for(int i:marks){
            System.out.println(i);
        }

        String [] cars = {"maruti", "suzuki", "innova"};
        for(String value:cars){
            System.out.println(value);
        }


        // 2 dimensional array :-
        int [][] matrix = {{1,23,35}, {12,543}};
        System.out.println(matrix[0]);
        System.out.println(matrix[0][2]);
    }
}


