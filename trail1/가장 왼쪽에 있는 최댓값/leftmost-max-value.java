import java.util.Scanner;

public class Main {
    private static final int INT_MIN = Integer.MIN_VALUE;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int index = n;
        while (true) {
            if (index == 0) {
                break;
            }

            int maxValue = INT_MIN;
            int candidate = index;
            for (int i = index - 1; i >= 0; i--) {
                if (maxValue <= arr[i]) {
                    maxValue = arr[i];
                    candidate = i;
                }
            }

            index = candidate;
            System.out.print(index + 1 + " ");
        }
    }
}