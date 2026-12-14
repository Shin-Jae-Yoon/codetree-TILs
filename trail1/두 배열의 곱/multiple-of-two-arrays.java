import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] firstArr = new int[4][4];
        int[][] secondArr = new int[4][4];

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                firstArr[i][j] = sc.nextInt();
            }
        }

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                secondArr[i][j] = sc.nextInt();
            }
        }

        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(firstArr[i][j] * secondArr[i][j] + " ");
            }

            System.out.println();
        }
    }
}