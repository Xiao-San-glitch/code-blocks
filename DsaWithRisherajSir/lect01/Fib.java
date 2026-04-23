package DsaWithRisherajSir.lect01;
public class Fib {

    static int findElement(int arr[], int target){
       for(int i = 0; i<arr.length; i++){
           if(target == arr[i]){
             return  arr[i];
           }
       }
      return -1;
    }
    public static void main(String[] args){
        
        int arr[] = {2, 5, 6, 3, 6, 7, 8};
        int target = 5;
        int finalTarget = findElement(arr, target);
        System.out.println(finalTarget);
        // fib of 8 :
    //     int fact = 1;
    //     int n = 5;
    //     int factOfn = 1;
    //    while(n > 0){
    //     factOfn = factOfn * (n-1);
        
    //      fact = fact * factOfn;
    //      n--;
    //      if(n == 1){
    //         fact = 1;
    //         return;
    //     }
    //    }

    //    System.out.println(fact);
    }
}