import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        int n = sc.nextInt();

        for (int row = 0; row < n; row++) {
            for (int col = 1; col <= n; col++) {
                sb.append(row + 1);
            }
            sb.append("\n");
        }
        System.out.print(sb.toString());
    }
}
