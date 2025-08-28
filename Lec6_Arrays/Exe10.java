
package Lec6_Arrays;
   import java.util.Arrays;
import java.util.Scanner;

public class Exe10 {
    public static void main(String[] args) {
     
        Scanner v = new Scanner(System.in);
        
        System.out.println("nhap t1: ");
        int n1 = v.nextInt();
        int[] a1 = new int[n1];
        System.out.println("cac phan tu: ");
        for (int i = 0; i < n1; i++) {
            a1[i] = v.nextInt();
        }
        
        System.out.println("nhap t2: ");
        int n2 = v.nextInt();
        int[] a2 = new int[n2];
        System.out.println("cac phan tu: ");
        for (int i = 0; i < n2; i++) {
            a2[i] = v.nextInt();
        }
        
        int[] result = new int[n1 + n2];
        for (int i = 0; i < n1; i++) {
            result[i] = a1[i];
        }
        for (int i = 0; i < n2; i++) {
            result[n1 + i] = a2[i];
        }
        
        System.out.println("t1: " + Arrays.toString(a1));
        System.out.println("t2: " + Arrays.toString(a2));
        System.out.println("sau khi gop: " + Arrays.toString(result));
        
        
    }
}
    
    

