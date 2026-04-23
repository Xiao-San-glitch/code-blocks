package Lec9;

import java.util.Scanner;

public class arrfind {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the length of array");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("enter the data to find");
        int a = sc.nextInt();

        System.out.println("enter the data");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int j = 0; j < n; j++) {
            if (arr[j] == a) {
                System.out.println("data is present");
            }

        }

    }

}
