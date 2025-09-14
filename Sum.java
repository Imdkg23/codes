package codes;
public class Sum {

    public static int Magic(int r, int c, int a[][]) {
        int count = 0;

        for (int i = 0; i < r; i++) {
            int sum = 0;
            for (int j = 0; j < c; j++) {
                if (a[i][j] % 2 != 0) {  // pick only odd numbers
                    sum += a[i][j];
                }
            }
            if (sum % 2 == 0 && sum != 0) {  // check after finishing row
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int r = 3;
        int c = 2;
        int a[][] = {{2, 4}, {0, 0}, {11, 11}};

        System.out.println(Magic(r, c, a)); // expected output: 1
    }
}
