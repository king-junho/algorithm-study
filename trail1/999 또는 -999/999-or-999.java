import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int minValue = Integer.MAX_VALUE;
        int maxValue = Integer.MIN_VALUE;

        while (true) {
            int n = sc.nextInt();

            if (n == 999 || n == -999) {
                break;
            }
            if (n < minValue) {
                minValue = n;
            }
            if (n > maxValue) {
                maxValue = n;
            }
        }
        System.out.printf("%d %d", maxValue, minValue);
    }
}
