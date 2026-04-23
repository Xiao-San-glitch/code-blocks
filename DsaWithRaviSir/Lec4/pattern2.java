package Lec4;

import java.util.Scanner;

public class pattern2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
         System.out.println("enter the no. of rows");

        int r= sc.nextInt();
       

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= i; j++){
            System.out.print(" ⭐️ ");    

            }
            System.out.println();
        }

            
        System.out.println("using while");

        int n=1;

        while(n<=r){
            int m=1;
            while(m<=n){
                System.out.print("😊");
                m++;

            }
            System.out.println("");
            n++;
                
        }
    }

    
}

