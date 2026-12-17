import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuffer sb = new StringBuffer();
        int n = sc.nextInt();
        int cnt = 0;

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                sb.append((char) ('A' + cnt++));
            }
            sb.append("\n");
        }
        System.out.print(sb.toString());
    }
}
