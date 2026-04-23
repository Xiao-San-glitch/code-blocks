package Lec4;

import java.util.Scanner;

public class pattern4 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        System.out.println("enter the no. of rows");

        int n= sc.nextInt();

        // for (int i = 1; i <=n; i++){

            
        // }
        System.out.println("using while");
        int a=n-1;  
        int b =1; 
        int c =1;

    
        while(c<=n){
            int j=1;
            while(j<=a){
                System.out.print("    ");
                j++;
            }
            
            int k=1;
            while(k<=b){
                System.out.print(" ⭐️ ");
                k++;

                
            }
            System.out.println();
            a --;
            b++;
            c++;


        }
    }
    
}
