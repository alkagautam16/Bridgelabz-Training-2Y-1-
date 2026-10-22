package String.practice;

import java.util.Scanner;

public class distinct {
    public static void main (String[]args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] arr = new int[n];
        //taking array input
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();

        }
        //  first window
        int sum = 0;
        for (int i = 0; i < k; i++) {
            sum = sum + arr[i];
        }
        int max = sum;
        for (int i = k; i < n; i++) {
            sum += arr[i];
            sum -= arr[i - k];
            if (sum > max) {
                max = sum;
            }
        }

        double average = (double) max / k;
        System.out.printf("%5.5f", average );
    }
}

