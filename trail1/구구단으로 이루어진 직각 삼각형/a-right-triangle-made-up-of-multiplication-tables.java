import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuffer sb = new StringBuffer();
        int n = sc.nextInt();

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n - row + 1; col++) {
                sb.append(String.format("%d * %d = %d", row, col, row * col));
                if (col != n - row + 1) {
                    sb.append(" / ");
                }
            }
            sb.append("\n");
        }
        System.out.print(sb.toString());
    }
}
