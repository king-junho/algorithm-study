import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuffer sb = new StringBuffer();
        int a = sc.nextInt();
        int b = sc.nextInt();

        for (int i = 2; i <= 8; i += 2) {
            for (int col = b; col >= a; col--) {
                sb.append(String.format("%d * %d = %d ", col, i, col * i));
                if (col != a) {
                    sb.append("/ ");
                }
            }
            sb.append("\n");
        }
        System.out.print(sb.toString());
    }
}
