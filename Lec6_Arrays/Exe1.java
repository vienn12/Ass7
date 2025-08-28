package Lec6_Arrays;

import java.util.Scanner;

public class Exe1 {

    public static void main(String[] args) {
        Scanner v = new Scanner(System.in);
        int n = v.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) {
            arr[i] = v.nextInt();
        }

        int max = arr[0];
        int min = arr[0];

        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("The maximum value is: " + max);
        System.out.println("The minimum value is: " + min);

    }
}
