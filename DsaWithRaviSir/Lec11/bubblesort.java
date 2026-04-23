package Lec11;

import java.util.Scanner;

public class bubblesort {
    public static int[] balloon(int[]arr){
        for (int i = 0; i <arr.length; i++) {
            for (int j = 0; j < arr.length-i-1; j++) {
                if (arr[j]>arr[j+1]){
                    
                    
                }
                
            }
            
        }
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int  arr[]= new int [n];
        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
         for (int j = 0; j < n; j++) {

            System.out.print(arr[j]+ " ");

        }
        
        
    }
    
}
