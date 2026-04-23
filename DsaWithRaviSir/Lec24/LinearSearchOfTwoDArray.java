package Lec24;

import java.util.Scanner;

public class LinearSearchOfTwoDArray {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number of Rows: ");
        int m = sc.nextInt();

        System.out.print("Enter Number of Columns: ");
        int n = sc.nextInt();

        int [] [] arr = new int[m][n];

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                System.out.print("Enter row number : " + i + " enter col: " + j + '\n');
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println();

        System.out.print("Enter The Number You Want to Search: ");
        int target = sc.nextInt();

        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(target == arr[i][j]){
                    System.out.print("Your number is st index: " + i + " " + j);
                }

            }
        }

        sc.close();
    }
}