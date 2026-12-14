import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int a = sc.nextInt();
        int b = sc.nextInt();

        sb.append(a / b);
        sb.append(".");

        for (int i = 0; i < 20; i++) {
            a = (a % b) * 10;
            sb.append(a / b);
        }
        System.out.print(sb.toString());
    }
}
