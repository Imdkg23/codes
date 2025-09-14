package codes;
import java.util.*;

public class Balloon {

    public static int number(int n, int balloons[], int cost[], int budget) {
        int result = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int totalCost = cost[i] + cost[j];
                if (totalCost <= budget) {
                    int totalBalloons = balloons[i] + balloons[j];
                    result = Math.max(result, totalBalloons);
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of array :");
        int n = sc.nextInt();

        int balloons[] = new int[n];
        int cost[] = new int[n];

        System.out.println("Enter the number of balloons in each packet :");
        for (int i = 0; i < n; i++) {
            balloons[i] = sc.nextInt();
        }

        System.out.println("Enter the cost of each packet :");
        for (int i = 0; i < n; i++) {
            cost[i] = sc.nextInt();
        }

        System.out.println("Enter the Budget :");
        int budget = sc.nextInt();

        System.out.println("The result is : " + number(n, balloons, cost, budget));
    }
}
