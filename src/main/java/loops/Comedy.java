package loops;

import java.util.Scanner;

public class Comedy {
    public static void main(String[] args) {
        //loops (while), incrementing
//        int count = 1;
//
//        while(count <= 99) {
//            System.out.println("count: " + count);
//            count++;//6
//        }


        //loops, decrementing
//        int count = 5;
//
//        while(count != 0) {
//            System.out.println("count: " + count);
//            count--;
//        }



        int customers = 100;

        String[] names = {"anar", "leyla", "mecnun", "alfa"};

        for(int i=0; i<names.length; ++i) {
            if(names[i].equals("alfa")) {
                System.out.println(names[i]);
                break;
            }
        }

//        //mushteri sayini mene ver, 40 ci mushteride kodu sindir
//        for(int i=1; i<=customers; ++i) {
//            if(i == 40) {
//                continue;
//            }
//            System.out.println(i);
//        }




//        Scanner sc = new Scanner(System.in);
//        System.out.println("enter parol:");
//        String parol = sc.nextLine();
//        int count = 3;
//
//        while(!parol.equals("12345")){
//            System.out.println("wrong parol");
//            count--;
//            parol = sc.nextLine();
//            if(count == 0){
//                System.out.println("siz 5 deqiqelik bloklandiniz");
//                break;
//            }
//        }
//
//        System.out.println("ugurla daxil oldunuz");




    }
}
