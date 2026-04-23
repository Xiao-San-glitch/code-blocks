package Lec9;

import java.util.Scanner;

public class min {
    public static int hell(int arr[]){
        int min = arr[0];
        for (int i = 0; i < arr.length; i++){
            if (arr[i]<arr[0]){
                min =arr[i];

            }
        }
        return min;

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

        int minimum =hell(arr);
        System.out.println("the minimum no. is:"  + minimum);
    }      
    
}
