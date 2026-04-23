package Lec2;
import java.util.Scanner;
public class muloftable {
    public static void main(String[] args) {
        
    
        Scanner input = new Scanner(System.in);

        System.out.print("enter a number:");

        int a = input.nextInt();

        for(int i =1;i<=10 ;i++){
            System.out.println(a+ " * " + i + " = " + a*i);
        }

    }
}
