package String.leetcode;

import java.util.Scanner;

public class leetcode_2176 {
    public static  void main (String[]args){
        Scanner sc = new Scanner(System.in);
        int size = sc.nextInt();
        int nums[]= new int[size];
        for(int i =0;i<nums.length;i++){
            nums[i]=sc.nextInt();
        }
        int k = sc.nextInt();
        int count = 0;
        for(int i = 0;i<nums.length;i++){
            for(int j = i + 1;j<nums.length;j++){
                if(nums[i]==nums[j]&&(i*j)%k==0){
                    count++;
                }

            }

        }
         System.out.println(count);

    }
}
