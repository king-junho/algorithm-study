import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        long minValue = Long.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            long x = sc.nextLong();

            if (minValue > x) {
                minValue = x;
                count = 1;
            } else if (minValue == x) {
                count++;
            }
        }
        System.out.printf("%d %d", minValue, count);
    }
}
