package array.slidingWindow;

import java.util.Scanner;

public class TwoPoints {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[]= new int[n];
        for(int i = 0;i<n;i++){
         arr[i]=sc.nextInt();
        }
        int target = sc.nextInt();
        for(int i = 0;i<n;i++){
            for(int j = 1;j<n;i++){
                if(arr[i]+arr[j]==target){
                    System.out.println(i+" "+j);
                    return;
                }
            }
        }
    }
}
