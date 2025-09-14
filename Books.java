package codes;
import java.util.Arrays;

public class Books {

    public static int maxBooks(int[] A, int N, int size) {
        Arrays.sort(A);  // sort to pick smallest times first
        int count = 0, total = 0;

        for (int i = 0; i < size; i++) {
            if (total + A[i] <= N) {
                total += A[i];
                count++;
            } else {
                break; // stop when exceeding available hours
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] A1 = {4, 2, 3, 1};
        int N1 = 5;
        int size1 = 4;

        int[] A2 = {5, 3, 2, 8};
        int N2 = 10;
        int size2 = 4;

        System.out.println(maxBooks(A1, N1, size1)); // Output: 2
        System.out.println(maxBooks(A2, N2, size2)); // Output: 3
    }
}
