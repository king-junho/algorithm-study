import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int col = 0; col < n; col++) {
            System.out.print("* ");
        }
        System.out.println();

        for (int row = 1; row < n; row++) {
            //공백
            for (int col = 0; col < row; col++) {
                System.out.print("  ");
            }

            // *
            for (int col = row; col < n; col++) {
                if (col % 2 != 0) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
