import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] arr = new char[6][4];

        for (int r = 1; r <= 5; r++) {
            for (int c = 1; c <= 3; c++) {
                arr[r][c] = sc.next().toUpperCase().charAt(0);
            }
        }

        for (int r = 1; r <= 5; r++) {
            for (int c = 1; c <= 3; c++) {
                System.out.print(arr[r][c] + " ");
            }
        
            System.out.println();
        }
    }
}