import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = 0;

        for (int row = 0; row < 2 * n; row++) {
            if (row % 2 == 0) {
                for (int col = 0; col < n - cnt; col++) {
                    System.out.print("* ");
                }
                cnt++;
            } else {
                for (int col = 0; col < cnt; col++) {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }

    }
}
