import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = 0;

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (row == 0 || col == n - 1) {
                    System.out.print("* ");
                } else {
                    if (col < cnt) {
                        System.out.print("* ");
                    } else {
                        System.out.print("  ");
                    }
                }
            }
            cnt++;
            System.out.println();
        }

    }
}
