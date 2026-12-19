import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int minValue = Integer.MAX_VALUE;
        int maxValue = 0;

        for (int i = 0; i < 10; i++) {
            int n = sc.nextInt();

            if (n < 500 && maxValue < n) {
                maxValue = n;
            } else if (n > 500 && minValue > n) {
                minValue = n;
            }
        }

        System.out.printf("%d %d", maxValue, minValue);
    }
}
