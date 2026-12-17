import java.util.Scanner;

public class Main {
    public static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean threeDivisor(int n) {
        int sqrt_n = (int) Math.sqrt(n);

        if (sqrt_n * sqrt_n == n && isPrime(sqrt_n)) {
            return true;
        } else {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int start = sc.nextInt();
        int end = sc.nextInt();
        int count = 0;

        for (int i = start; i <= end; i++) {
            if (threeDivisor(i)) {
                count++;
            }
        }
        System.out.print(count);
    }
}
