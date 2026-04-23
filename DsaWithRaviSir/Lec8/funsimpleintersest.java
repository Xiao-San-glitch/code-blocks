package Lec8;
import java.util.Scanner;


public class funsimpleintersest{

    public static void SI(float p, float r, float t){
        System.out.println("SI is :" + (p*r*t)/100);
    }
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("enter the principle amount");

        float p = sc.nextFloat();
        System.out.println("rate of interest");
        float r = sc.nextFloat();
        System.out.println("time");
        float t =sc.nextFloat();

        SI(p,r,t);



    }
}