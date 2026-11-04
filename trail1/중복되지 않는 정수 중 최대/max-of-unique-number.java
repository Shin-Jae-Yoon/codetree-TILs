import java.util.Scanner;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int[] arr = new int[N + 1];
        int[] countArr = new int[1001];

        for (int i = 1; i <= N; i++) {
            arr[i] = sc.nextInt();
            countArr[arr[i]]++;
        }

        int maxValue = -1;
        for (int i = 1; i <= 1000; i++) {
            if (countArr[i] == 1 && maxValue < i) {
                maxValue = i;
            }
        }

        System.out.print(maxValue);
    }
}