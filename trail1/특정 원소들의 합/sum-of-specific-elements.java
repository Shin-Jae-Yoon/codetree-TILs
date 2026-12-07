import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] arr = new int[5][5];

        for (int r = 1; r <= 4; r++) {
            for (int c = 1; c <= 4; c++) {
                arr[r][c] = sc.nextInt();
            }
        }

        int sum = 0;

        for (int r = 1; r <= 4; r++) {
            for (int c = 1; c <= 4; c++) {
                if (r < c) {
                    continue;
                }

                sum += arr[r][c];
            }
        }

        System.out.print(sum);
    }
}