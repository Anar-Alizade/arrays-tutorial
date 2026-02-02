package arrays.multi_dimentional;

public class ArraysMulti {
    public static void main(String[] args) {

        //one dimentional
//        int[] numbers2 = {1, 2, 3, 4, 5, 6};

//        for(int i=0; i<numbers2.length; i++) {
//            System.out.println(numbers2[i]);
//        }


        //two dimentional
        int[][] numbers = {
                {1, 2, 3, 4, 5, 6},
                {7, 8, 9, 10, 11, 12},
                {13, 14, 15, 16, 17, 18}
        };
        for (int i = 1; i < numbers.length; i++) {
            for (int j = 0; j < numbers[i].length; j++) {
                System.out.print(numbers[i][j] + ", ");
            }
            System.out.println();
        }


    }
}
