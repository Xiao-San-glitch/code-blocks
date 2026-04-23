public class binarysearch {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6,7,8,};
        int target = 6;
        int i = 0;
        int j = arr.length-1;
        while (i<=j){
            int mid = (i+j)/2;
            if(arr[mid] == target){
                System.out.println(mid);
                return;

            }else if(arr[mid]<target){
                i = mid+1;
            }else if(arr[mid]>target){
                j=mid-1;
            }else{
                System.out.println("not found ");
            }

            }
        }
    }
    

