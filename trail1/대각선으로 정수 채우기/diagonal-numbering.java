import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int cnt = 1;

        int[][] arr = new int[n][m];

        for (int startCol = 0; startCol < m; startCol++) {
            int r = 0;
            int c = startCol;
            while (r < n && c >= 0) {
                arr[r][c] = cnt++;
                r++;
                c--;
            }
        }

        for (int startRow = 1; startRow < n; startRow++) {
            int r = startRow;
            int c = m - 1;
            while (r < n && c >= 0) {
                arr[r][c] = cnt++;
                r++;
                c--;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

    }
}
