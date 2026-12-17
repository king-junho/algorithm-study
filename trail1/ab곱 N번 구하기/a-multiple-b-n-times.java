import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuffer sb = new StringBuffer();
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            int mul = 1;

            for (int j = a; j <= b; j++) {
                mul *= j;
            }
            sb.append(mul).append("\n");
        }
        System.out.print(sb.toString());
    }
}
