package Lec24;

import java.util.Scanner;

public class BinarySearchOf2DArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Enter Number of Rows: ");
        int m = sc.nextInt();

        System.out.print("Enter Number of Columns: ");
        int n = sc.nextInt();

        int[][] arr = new int[m][n];


        System.out.println("Enter Elements Row by Row: ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }


        System.out.println("Your 2D Array: ");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }


        System.out.print("Enter The Number You Want to Search: ");
        int target = sc.nextInt();


        int start = 0;
        int end = m * n - 1;
        boolean found = false;

        while (start <= end) {
            int mid = start + (end - start) / 2;  


            int row = mid / n;
            int col = mid % n;

            if (arr[row][col] == target) {
                System.out.println("Found at Row: " + row + ", Column: " + col);
                found = true;
                break;

            } else if (arr[row][col] < target) {
                start = mid + 1;   

            } else {
                end = mid - 1;   
            }
        }

        if (!found) {
            System.out.println("Element Not Found!");
        }

        sc.close();
    }
}
