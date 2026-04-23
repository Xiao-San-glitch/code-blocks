package Lec6;

import java.util.Scanner;

public class numberpyramid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter no.");

        int height = sc.nextInt();
        int space = height - 1;
        int star = 1;
        int num=1;

        for (int i = 1; i <= height; i++) {

            // Print spaces
            for (int j = 1; j <= space; j++) {
                System.out.print("  ");
            }

            // Print stars
            for (int k = 1; k <= star; k++) {
                System.out.print(num+" ");
            }

            System.out.println();
            space--;
            star += 2;
            num++;

        }

        sc.close();
    }
}
