import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = 1;
        for (int row = 0; row < 2 * n - 1; row++) {
            for (int col = 0; col < cnt; col++) {
                System.out.print("* ");
            }
            if (row < n - 1) {
                cnt++;
            } else {
                cnt--;
            }

            System.out.println();
        }

    }
}
