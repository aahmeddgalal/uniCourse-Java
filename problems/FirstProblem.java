package problems;

import java.util.Scanner;

public class FirstProblem {
  public static void main(String[] args) {
   Scanner input = new Scanner(System.in);
   
   int n = input.nextInt();
   int nums[] = new int[n];
   int sum = 0;
   int numOfEven = 0;
   
   for (int i = 0; i < n; i++) {
     int k = input.nextInt();
     nums[i] = k;
     sum += nums[i];
     if (nums[i] % 2 == 0) {
       numOfEven ++;
      }
    }

    int mx = nums[0];
    int mn = nums[0];

   for (int i = 0; i < n; i++) {
     if (nums[i] > mx) {
       mx = nums[i];
     }

     if (nums[i] < mn) {
       mn = nums[i];
     }
   }

   System.out.println(sum);
   System.out.println(mx);
   System.out.println(mn);
   System.out.println(numOfEven);

   for (int i = nums.length - 1; i >= 0; i--) {
    System.out.println(nums[i]);
   }


   input.close();
  } 
}

/*
  Integer.MIN_VALUE = -2147483648
  Integer.MAX_VALUE =  2147483647
*/