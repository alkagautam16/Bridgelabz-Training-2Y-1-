package Arrays1.slidingWindow;

import java.util.Scanner;

public class linearsearch {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size:");
        int n = sc.nextInt();
        int[]arr= new int[n];
        System.out.println("enter a elemnts:");
        for(int i = 0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("enter a target:");
        int target = sc.nextInt();
        int index  = -1;
        for(int i = 0;i<n;i++){
            if(arr[i]==target){
                index = i;
                break;
            }
        }
        if(index !=-1){
            System.out.println("found:"+index);
        }else{
            System.out.println("not found:");
        }



    }
}
