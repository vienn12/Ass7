package Lec6_Arrays;

import java.util.Arrays;
import java.util.Scanner;

public class Exe9 {

    public static void main(String[] args) {
        Scanner v = new Scanner(System.in);
        
        System.out.println("nhap: ");
        int n = v.nextInt();
        int[] arr = new int[n];
        
        System.out.println("cac phan tu mang: ");
        for (int i = 0; i < n; i++) {
            arr[i] = v.nextInt();
        }
        
        System.out.println("t1: ");
        int index1 = v.nextInt();
        System.out.println("t2: ");
        int index2 = v.nextInt();
        
        System.out.println("mang: " + Arrays.toString(arr));
        
   
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
        
        System.out.println("sau khi doi: " + Arrays.toString(arr));
        
        
    }
}