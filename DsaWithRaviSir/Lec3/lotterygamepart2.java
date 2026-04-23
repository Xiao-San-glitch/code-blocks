package Lec3;

import java.util.Scanner;

public class lotterygamepart2 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a = sc.nextInt();

        if(a>=300 && a<=460){
            System.out.println("the prize is MacBook");
            if(a>=300 && a<=380){
                System.out.println("Model: M1 Mac");
            }
            else if(a>=381 && a<460){
                System.out.println("Model: M2 Mac");
            }

        }
        else if(a>=200 && a<=280){
            System.out.println("the prize is kurkure");
            if(a>=200 && a<=240){
                System.out.println("flavour:chilli kurkure");
            }
            else if(a>=241 && a<=280){
                System.out.println("flavour:onion kurkure");
            }
        }
        else if(a>=1100 && a<=1500){
            System.out.println("the prize is Cycle");
            if(a>=1100 && a<=1300){
                System.out.println("Brand: Aavon Cycle");
            }
            else if(a>=1301 && a<=1500){
                System.out.println("Brand: Hero Cycle");
            }
        }
        else if(a>=50 && a<=80){
            System.out.println("the prize is Bike");
            if(a>=50 && a<=65){
                System.out.println("Model: bullet");
            }
            else if(a>=65 && a<=80){
                System.out.println("Model: Rajdoot");

            }
        }
        else{
            System.out.println("\"Better luck nxt time\"");
        }


    }
}
