import java.util.Scanner;

public class Main {
    private static final int STANDARD = 500;
    private static final int INT_MAX = Integer.MAX_VALUE;
    private static final int INT_MIN = Integer.MIN_VALUE;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[11];

        for (int i = 1; i <= 10; i++) {
            arr[i] = sc.nextInt();
        }

        int maxValueUnderStandard = INT_MIN;
        int minValueOverStandard = INT_MAX;

        for (int i = 1; i <= 10; i++) {
            if (arr[i] < STANDARD && maxValueUnderStandard <= arr[i]) {
                maxValueUnderStandard = arr[i];
            }

            if (arr[i] > STANDARD && minValueOverStandard >= arr[i]) {
                minValueOverStandard = arr[i];
            }
        }

        System.out.print(maxValueUnderStandard + " " + minValueOverStandard);
    }
}