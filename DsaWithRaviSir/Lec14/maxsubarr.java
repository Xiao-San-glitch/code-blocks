package Lec14;

import java.util.Scanner;

public class maxsubarr {

    public static int maxSubArray(int[] nums) {

        int sum = 0;
        int ans = Integer.MIN_VALUE;

        for (int i = 1; i < nums.length; i++) {
            sum = Math.max(nums[i], sum + nums[i]);
            ans = Math.max(ans, sum);
        }

        return ans;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int j = 0; j < n; j++) {
            System.out.print(arr[j] + " ");
        }

        System.out.println();

        int result = maxSubArray(arr);

        System.out.println(result);

        sc.close();
    }
}