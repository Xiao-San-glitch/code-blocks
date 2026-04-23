package Lec4;

import java.util.Scanner;

public class pattern5 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("ewnter the no. of rows");

        int n= sc.nextInt();
        int space = 1;
        int star= n;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=space; j++){
                System.out.print("  ");

            }
            for(int k =1 ; k<= star ; k++){
                System.out.print("* ");
            }
            System.out.println();
            space++;
            star --;

        }

    }
}
