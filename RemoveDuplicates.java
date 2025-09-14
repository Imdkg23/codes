package codes;
import java.util.*;

public class RemoveDuplicates {

    public static int[] removeDuplicates(int arr[], int n) {
        if (n == 0 || n == 1) {
            return arr; // If array has 0 or 1 element, return as is
        }

        int[] temp = new int[n];
        int j = 0;

        for (int i = 0; i < n - 1; i++) {
            if (arr[i] != arr[i + 1]) {
                temp[j++] = arr[i]; // copy only unique
            }
        }

        // copy the last element
        temp[j++] = arr[n - 1];

        // create a new array of size j (unique elements only)
        int[] result = new int[j];
        for (int i = 0; i < j; i++) {
            result[i] = temp[i];
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array :");
        int n = sc.nextInt();

        System.out.println("Enter the sorted elements :");
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int[] unique = removeDuplicates(arr, n);

        System.out.println("Array with unique elements: " + Arrays.toString(unique));
    }
}
