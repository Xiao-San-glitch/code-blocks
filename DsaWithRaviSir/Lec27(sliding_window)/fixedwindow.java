package Lec27;

import java.util.Scanner;

public class fixedwindow {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println(" enter elements");

        for (int i = 0; i < n; i++) {
            arr[i]= sc.nextInt();
        }
        System.out.println("value of k");
        int k= sc.nextInt();
        int i=0;
        int j=0;
        int sum=0;
        int ans=sc.nextInt();

        while(j<n){
            if(j-2+1<k){
                sum=sum+arr[j];
                j++;
            }
            else{
                ans=Math.max(ans,sum);
                sum=sum + arr[j];
                j++;
                sum=sum-arr[j];
                i++;
            }
        }


    }
    
}
