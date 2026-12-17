import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = 0;

        for (int i = 0; i < n; i++) {
            //공백
            for (int j = 0; j < i; j++) {
                System.out.print("  ");
            }

            //숫자
            for (int j = 0; j < n - i; j++) {
                System.out.print(cnt + 1 + " ");
                cnt = (cnt + 1) % 9;
            }
            System.out.println();
        }
    }
}
