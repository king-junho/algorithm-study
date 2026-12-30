import java.util.Scanner;

public class Main {
    public static int getGcd(int a, int b) {
        int min = Math.min(a, b);
        int max = Math.max(a, b);
        int result = 1;

        for (int i = 1; i <= min; i++) {
            if (min % i == 0 && max % i == 0) {
                result = i;
            }
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int gcd = getGcd(n, m);

        System.out.print(gcd * (n / gcd) * (m / gcd));
    }
}
