package Lec5;

import java.util.Scanner;

public class pattern10{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the no.: ");
        int n = sc.nextInt();

        int space = 0;
        int star = 2*n-1;

        for (int i = 1; i <= n; i++) {


            for (int j = 1; j <= space; j++) {
                System.out.print(" ");
            }


            for (int k = 1; k <= star; k++) {
                System.out.print("*");
            }

            System.out.println();
            space++;
            star -= 2;
        }
    }
    
}
