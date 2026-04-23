package Lec3;

import java.util.Scanner;

public class ap {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the 1st term a:");
        int a = sc.nextInt();
        System.out.println("enter the common difference d:");
        int d = sc.nextInt();

        System.out.println("write no. of terms n:");
        int n= sc.nextInt();
        
        int c = a;
        for(int i= 1;i<=n;i++){
            System.out.print( c +",");
            c = c + d;

        }


        

    }
    
}
