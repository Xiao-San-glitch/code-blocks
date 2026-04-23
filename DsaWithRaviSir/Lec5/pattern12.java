package Lec5;


import java.util.Scanner;

public class pattern12{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {


            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }


            for (int s = 1; s <= 2 * (n - i); s++) {
                System.out.print("  ");
            }


            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}


