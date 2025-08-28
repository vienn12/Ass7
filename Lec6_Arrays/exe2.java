package Lec6_Arrays;

import java.util.Scanner;

public class exe2 {

    public static void main(String[] args) {
        Scanner v = new Scanner(System.in);
        System.out.println("nhap");
        int n = v.nextInt();
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = v.nextInt();
        }

        for (int i = 0; i < n / 2; i++) {
            int temp = numbers[i];
            numbers[i] = numbers[n - 1 - i];
            numbers[n - 1 - i] = temp;
        }
    
        System.out.println("mang sau khi dao nguoc:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
     
    }
}