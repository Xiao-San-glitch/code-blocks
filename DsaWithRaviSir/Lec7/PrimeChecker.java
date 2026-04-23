package Lec7;

import java.util.Scanner;

public class PrimeChecker{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number to check Prime or Not : ");
        int n = sc.nextInt();
        int isPrime = 1; 
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
            isPrime = 0;
            System.out.println(n);
            break;
            }
        }
        if(isPrime == 1){
            System.out.println("Prime Number!!");
        }else{
            System.out.println("Not a Prime Number");
        }
        sc.close();

       }
}
