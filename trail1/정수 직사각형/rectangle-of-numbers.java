import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();
        int[][] arr2d = new int[N + 1][M + 1];
        
        int num = 1;
        for (int r = 1; r <= N; r++) {
            for (int c = 1; c <= M; c++) {
                arr2d[r][c] = num;
                num++;
            }
        }

        for (int r = 1; r <= N; r++) {
            for (int c = 1; c <= M; c++) {
                System.out.print(arr2d[r][c] + " ");
            }

            System.out.println();
        }
    }
}