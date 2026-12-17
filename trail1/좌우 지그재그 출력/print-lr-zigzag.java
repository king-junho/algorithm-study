import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int cnt = 1;

        for (int row = 0; row < n; row++) {
            if (row % 2 == 0) {
                for (int col = 0; col < n; col++) {
                    System.out.print(cnt + col + " ");
                    if (col == n - 1) {
                        cnt = (cnt + col) + n;
                    }
                }
            } else {
                for (int col = 0; col < n; col++) {
                    System.out.print(cnt - col + " ");
                    if (col == n - 1) {
                        cnt = (cnt - col) + n;
                    }
                }
            }
            System.out.println();
        }

    }
}
