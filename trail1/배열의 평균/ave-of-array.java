import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rowSize = 2;
        int colSize = 4;

        int[][] arr = new int[rowSize + 1][colSize + 1];

        for (int r = 1; r <= rowSize; r++) {
            for (int c = 1; c <= colSize; c++) {
                arr[r][c] = sc.nextInt();
            }
        }

        // 가로 평균
        for (int r = 1; r <= rowSize; r++) {
            double sum = 0;

            for (int c = 1; c <= colSize; c++) {
                sum += arr[r][c];
            }

            System.out.printf("%.1f ", sum / colSize);
        }

        System.out.println();

        // 세로 평균
        for (int c = 1; c <= colSize; c++) {
            double sum = 0;

            for (int r = 1; r <= rowSize; r++) {
                sum += arr[r][c];
            }

            System.out.printf("%.1f ", sum / rowSize);
        }

        System.out.println();

        // 전체 평균
        double entireSum = 0;
        for (int r = 1; r <= rowSize; r++) {
            for (int c = 1; c <= colSize; c++) {
                entireSum += arr[r][c];
            }
        }

        System.out.printf("%.1f", entireSum / (rowSize * colSize));
    }
}