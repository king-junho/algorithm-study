import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuffer sb = new StringBuffer();
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                sb.append(String.format("%d * %d = %d", i, j, i * j));
                if (j != n) {
                    sb.append(", ");
                }
            }
            sb.append("\n");
        }
        System.out.print(sb.toString());
    }
}
