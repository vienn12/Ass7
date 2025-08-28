
package Lec6_Arrays;
import java.util.ArrayList;
import java.util.Scanner;
public class Exe5 {
    public static void main(String[] args) {
        
    
        Scanner scanner = new Scanner(System.in);
        ArrayList<Integer> Numbers = new ArrayList<>();
         System.out.println("nhap ");
        int n = scanner.nextInt();
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();
        }
       
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] % 2 == 0) {
                Numbers.add(numbers[i]);
            }
        }
        System.out.println("cac so chan: " + Numbers);
       
    }
}