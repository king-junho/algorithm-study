import java.util.Scanner;

public class Main {
    public static int getGCD(int a, int b) {
        int result = 1;
        int min = Math.min(a, b);
        int max = Math.max(a, b);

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

        System.out.print(getGCD(n, m));
    }
}
