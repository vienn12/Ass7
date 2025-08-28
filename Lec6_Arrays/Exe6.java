
package Lec6_Arrays;
import java.util.ArrayList;
import java.util.Scanner;

public class Exe6 {
    public static void main(String[] args) {
        Scanner v = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<>();
        int sum = 0;
        
        System.out.println("Nhap:");
        int num = v.nextInt();
        while (num != -1) {
            numbers.add(num);
            sum += num;
            num = v.nextInt();
        }
        
        System.out.println("Numbers entered: " + numbers + ", The sum is: " + sum);
       
    }
}