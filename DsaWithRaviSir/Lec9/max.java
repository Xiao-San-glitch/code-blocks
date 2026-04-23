package Lec9;

import java.util.Scanner;

public class max {
    public static int hell(int arr[]){
        int max = arr[0];
        for (int i = 0; i < arr.length; i++){
            if (arr[i]>arr[0]){
                max =arr[i];

            }
        }
        return max;

    }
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

        int maximum =hell(arr);
        System.out.println("the maximum no. is:"  + maximum);
    }      
}
