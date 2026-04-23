package Lec9;

import java.util.Scanner;

public class leftshift {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of array");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("enter the data");

        for (int i = 0; i < n; i++) {
            System.out.println("enter the " + (i+1) + " element :");
            arr[i] = sc.nextInt();
        }
    }    
}
   