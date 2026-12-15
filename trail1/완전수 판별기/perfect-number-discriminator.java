import java.util.Scanner;

public class Main {
    public static boolean isPerfect(int n) {
        int sum = 0;

        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                sum += i;
                if (i!=1 && i * i != n) {
                    sum += (n / i);
                }
            }
        }

        if (sum == n) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (isPerfect(n)) {
            System.out.print("P");
        } else {
            System.out.print("N");
        }

    }
}
