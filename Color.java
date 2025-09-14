package codes;
import java.util.*;

public class Color {

    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value of n :");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter the elements of array :");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("The elements of the array are :");
        for (int i = 0; i < n; i++) {
            System.out.println(a[i]);
        }

        
    }
}
