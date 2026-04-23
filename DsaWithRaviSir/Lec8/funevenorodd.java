package Lec8;


    import java.util.Scanner;

public class funevenorodd{
    public static void voidevenorodd(int m){
        if (m%2==0){
            System.out.println("even no.:");

        }
        else{
            System.out.println("odd no.:");
        }

            

    }
    

    public static String checkEvenOrOdd(int n) {
        if (n % 2 == 0) {
            return "Even";
        } else {
            return "Odd";
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a no. :");

        int n = sc.nextInt();
        String o =checkEvenOrOdd(n);
        voidevenorodd(n);
        System.out.println(o);

        sc.close();
    }
} 

