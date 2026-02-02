package methods;

import java.util.Scanner;

public class MethodTutorial {
    public static void main(String[] args) {
        /*
        method -> ishi kolaylashdirir
         */
        azerbaycaninPaytaxti();
        anarinMashini();
        yashHesablayan(2000);
        yashHesablayan(1999);
        faizHesablayan(12, 5);

    }


    static void azerbaycaninPaytaxti() { //parametrsiz
        System.out.println("Baki");
    }

    static void anarinMashini() {
        System.out.println("Mercedes");
    }

    static void yashHesablayan(int dogumIli) { //parametrli/dinamik
        System.out.println(2026 - dogumIli);
    }

    static void faizHesablayan(int a, int b) {
        System.out.println(a % b);
    }

}
