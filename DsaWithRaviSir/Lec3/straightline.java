package Lec3;
import java.util.Scanner;

public class straightline {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);

        System.out.println("enter x1");
        float x1=input.nextFloat();

        System.out.println("enter x2");
        float x2=input.nextFloat();

        System.out.println("enter x3");
        float x3=input.nextFloat();

        System.out.println("enter y1");
        float y1=input.nextFloat();


        System.out.println("enter y2");
        float y2=input.nextFloat();

        System.out.println("enter y3");
        float y3=input.nextFloat();

        float m1 = (y2-y1)/(x2-x1);

        float m2 = (y3-y2)/(x2-x2);

        if(m1==m2){
            System.out.println("this is a straight line");

        }
        else{
            System.out.println("not a straight line");

        }

    }

    
}
