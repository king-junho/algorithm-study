import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = n - 1;

        for (int row = 0; row < 2 * n - 1; row++) {
            //공백
            for (int col = 0; col < cnt; col++) {
                System.out.print("  ");
            }

            //@
            for (int col = 0; col < n - 1 - Math.abs(n - 1 - row) + 1; col++) {
                System.out.print("@ ");
            }

            cnt--;
            System.out.println();
        }
    }
}
