import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[][] arr = new int[n][n];
        int cnt = 1;
        boolean isUp = true;

        for (int col = n - 1; col >= 0; col--) {
            if (isUp) {
                for (int row = n - 1; row >= 0; row--) {
                    arr[row][col] = cnt++;
                }
                isUp = !isUp;
            } else {
                for (int row = 0; row < n; row++) {
                    arr[row][col] = cnt++;
                }
                isUp = !isUp;
            }
        }

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }
    }
}
