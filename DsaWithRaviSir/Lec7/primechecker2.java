package Lec7;

import java.util.Scanner;

public class primechecker2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER A NO.: ");
        int n = sc.nextInt();

        System.out.println("These are the Prime numbers:");

        for (int i = 2; i <= n; i++) {  
            int isPrime = 1;

            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    isPrime = 0;
                    break;
                }
            }

            if (isPrime == 1) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
