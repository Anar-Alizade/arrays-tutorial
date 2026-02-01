package arrays;

import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        int number1 = 10;
        int number2 = 20;
        int number3 = 30;
        int number4 = 40;
        System.out.println(number1);


        int[] numbers = {10, 20, 30, 40};
        System.out.println("uzunluq : " + numbers.length);

        System.out.println(numbers[1]);
        System.out.println(numbers[2]);

        //for-u tetbiq edek
        for(int i=0; i<numbers.length; i++) {
            System.out.println(numbers[i]);
        }




        //arrays in string
        String[] names = {"search", "home", "meetings",
        "notion AI", "inbox"};

        for(int i=0; i<names.length; i++) {
            System.out.println(names[i]);
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("----------------------");
        System.out.println("zehmet olmasa yuxaridakilardan" +
                " birini sechin");
        String name = scanner.nextLine();
        System.out.println("sizin sechiminiz: " + name);






        int[] numbers = new int[5];
        numbers[0] = 10;
        numbers[1] = 20;
        numbers[2] = 30;
        numbers[3] = 40;
        numbers[4] = 90;

        for(int i=0; i<numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
}
