import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < (n - row) * (n - row); col++) {
                if (col != 0 && col % (n - row) == 0) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
