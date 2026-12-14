import java.util.Scanner;

public class Main {
    public static boolean hasClapDigit(int n) {
        if (n % 3 == 0) {
            return true;
        }

        while (n > 0) {
            int divisor = n % 10;
            if (divisor == 3 || divisor == 6 || divisor == 9) {
                return true;
            }
            n /= 10;
        }

        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (hasClapDigit(i)) {
                System.out.print("0 ");
            } else {
                System.out.print(i + " ");
            }
        }
    }
}
