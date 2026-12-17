import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            //공백
            for (int j = 0; j < i; j++) {
                System.out.print("  ");
            }
            //숫지
            for (int j = i; j < n; j++) {
                System.out.print(n - j + " ");
            }
            System.out.println();
        }
    }
}
