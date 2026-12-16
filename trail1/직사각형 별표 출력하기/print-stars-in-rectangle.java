import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < m; col++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
