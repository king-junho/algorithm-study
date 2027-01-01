import java.util.Scanner;

public class Main {
    public static void calc(int a, int b) {
        if (a == Math.min(a, b)) {
            System.out.printf("%d %d", a * 2, b + 25);
        } else {
            System.out.printf("%d %d", a + 25, b * 2);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        calc(a, b);
    }
}
