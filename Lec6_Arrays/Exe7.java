
package Lec6_Arrays;
import java.util.ArrayList;
import java.util.Scanner;
public class Exe7 {
    public static void main(String[] args){
    
        Scanner v = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("nhap: ");
        int n = v.nextInt();
        for (int i = 0; i < n; i++) {
            list.add(v.nextInt());
        }

        ArrayList<Integer> result = new ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            int num = list.get(i);
            if (!result.contains(num)) {
                result.add(num);
            }
        }

        System.out.println("danh sach " + list);
        System.out.println("bo trung lap " + result);

 
    }
}