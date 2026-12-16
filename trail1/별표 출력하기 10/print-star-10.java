import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = 0;

        for (int row = 0; row < 2 * n; row++) {
            if (row % 2 == 0) {
                cnt++;
                for (int col = 0; col < cnt; col++) {
                    System.out.print("* ");
                }
            } else {
                for (int col = 0; col < n - cnt + 1; col++) {
                    System.out.print("* ");
                }
            }

            System.out.println();
        }

    }
}
