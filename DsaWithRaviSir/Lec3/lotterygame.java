package Lec3;

import java.util.Scanner;

public class lotterygame {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a = sc.nextInt();

        if(a>=300 && a<=460){
            System.out.println("the prize is MacBook");

        }
        else if(a>=200 && a<=280){
            System.out.println("the prize is kurkure");
        }
        else if(a>=1100 && a<=1500){
            System.out.println("the prize is Cycle");
        }
        else if(a>=50 && a<=80){
            System.out.println("the prize is Bike");
        }
        else{
            System.out.println("\"Better luck nxt time\"");
        }


    }
}
