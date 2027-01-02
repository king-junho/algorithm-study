import java.util.Scanner;
public class Main {
    public static int mul(int n) {
        if (n == 1) {
            return 2;
        } else if (n == 2) {
            return 4;
        }
        return (mul(n - 1) * mul(n - 2)) % 100;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.print(mul(n));
    }
}
