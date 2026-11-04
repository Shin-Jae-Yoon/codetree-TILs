import java.util.Scanner;

public class Main {
    private static final int INT_MAX = Integer.MAX_VALUE;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n + 1];
        
        for (int i = 1; i <= n; i++) {
            arr[i] = sc.nextInt();
        }

        int minDiff = INT_MAX;
        for (int i = 1; i <= n - 1; i++) {
            for (int j = i + 1; j <= n; j++) {
                int diff = arr[j] - arr[i];

                if (minDiff >= diff) {
                    minDiff = diff;
                }
            }
        }

        System.out.print(minDiff);
    }
}