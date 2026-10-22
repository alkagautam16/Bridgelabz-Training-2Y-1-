package String.practice;

import java.util.Arrays;


public class SecondLargeest {
    public static void main(String[] args){
        int arr[]= {1,4,3,6,9,8,9,6,4};
        Arrays.sort(arr);
        System.out.println("second larget number" +arr[arr.length-2]);
    }
}

