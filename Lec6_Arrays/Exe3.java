
package Lec6_Arrays;
import java.util.Scanner;

public class Exe3 {
    public static void main(String[] args) {
        Scanner v  = new Scanner(System.in);
        System.out.print("nhap : ");
        int n = v.nextInt();
        int[] arr = new int[n];
        System.out.println("nhap cac phan tu mang:");
        for (int i = 0; i < n; i++) {
            arr[i] = v.nextInt();
        }
        System.out.print("nhap so can dem: ");
        int X = v.nextInt();
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i]== X) count++;
        }
        System.out.println("so " + X + " xuat hien " + count + " trong mang.");
        
    }
}