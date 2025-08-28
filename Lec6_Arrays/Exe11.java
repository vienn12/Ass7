
package Lec6_Arrays;
import java.util.Arrays;
import java.util.Scanner;


public class Exe11 {
    public static void main(String[] args) {
        Scanner v = new Scanner(System.in);
        
        System.out.println("nhap: ");
        int n = v.nextInt();
        int[] array = new int[n];
        
        System.out.println("cac phan tu mang: ");
        for (int i = 0; i < n; i++) {
            array[i] = v.nextInt();
        }
        
        int largest = array[0];
        int secondLargest = array[0];
        
        for (int i = 1; i < n; i++) {
            if (array[i] > largest) {
                secondLargest = largest;
                largest = array[i];
            } else if (array[i] > secondLargest && array[i] < largest) {
                secondLargest = array[i];
            }
        }
        
        System.out.println("mang: " + Arrays.toString(array));
        System.out.println("phan tu lon t2: " + secondLargest);
        
  
    }
}