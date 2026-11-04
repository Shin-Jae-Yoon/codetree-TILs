import java.util.Scanner;

public class Main {
    private static final int INT_MAX = Integer.MAX_VALUE;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n + 1];

        int minValue = INT_MAX;
        int maxProfit = 0;

        for (int i = 1; i <= n; i++) {
            arr[i] = sc.nextInt();

            if (minValue > arr[i]) {
                minValue = arr[i];
            }

            int profit = arr[i] - minValue;

            if (maxProfit < profit) {
                maxProfit = profit;
            }
        }

        System.out.print(maxProfit);
    }
}