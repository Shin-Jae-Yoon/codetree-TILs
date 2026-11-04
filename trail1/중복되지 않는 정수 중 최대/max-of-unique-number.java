import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N];

        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        int maxValue = -1;
        for (int i = 0; i < N; i++) {
            int currentNum = arr[i];

            if (maxValue < currentNum) {
                int count = 0;

                for (int j = 0; j < N; j++) {
                    if (arr[j] == currentNum) {
                        count++;
                    }
                }

                if (count == 1) {
                    maxValue = currentNum;
                }
            }
        }

        System.out.print(maxValue);
    }
}