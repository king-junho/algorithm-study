import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int row = 0; row < 2 * n + 1; row++) {
            for (int col = 0; col < 2 * n + 1; col++) {
                if (row % 2 != 0 && col % 2 != 0) {
                    System.out.print("  ");
                }
                else {
                    System.out.print("* ");
                }
            }
            System.out.println();
        }

    }
}
