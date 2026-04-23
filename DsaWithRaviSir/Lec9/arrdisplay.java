package Lec9;

import java.util.Scanner;

public class arrdisplay {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter length");
        int n= sc.nextInt();
        
        int[]arr= new int[n];

        for (int i = 0; i < n ; i++) {
            System.out.print("enter the data:");
            arr[i]= sc.nextInt();

            
        }
         for (int j = 0; j < n; j++) {

            System.out.print(arr[j]+ " ");
         }
         


    }
    // static void display(int [] arr){
        // for (int i = 0; i < arr.length; i++) {
            // System.out.println(arr[i]+ " ");
            // 
        // }
    // }
    
}
