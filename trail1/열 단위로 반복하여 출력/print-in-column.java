import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int row = 0; row < n; row++) {
            for (int col = 1; col <= n; col++) {
                System.out.print(row + 1);
            }
            System.out.println();
        }
    }
}
