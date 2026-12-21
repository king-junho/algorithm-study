import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[][] arr = new int[n][n];

        for (int row = 0; row < n; row++) {
            arr[row][0] = 1;
            arr[row][row] = 1;
            for (int col = 1; col < n; col++) {
                if (row < col) {
                    break;
                }
                arr[row][col] = arr[row - 1][col - 1] + arr[row - 1][col];
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i < j) {
                    break;
                }
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
