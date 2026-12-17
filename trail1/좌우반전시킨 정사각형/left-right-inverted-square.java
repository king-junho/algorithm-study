import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = n; col > 0; col--) {
                System.out.print(row * col + " ");
            }
            System.out.println();
        }
    }
}
