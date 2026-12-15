import java.util.Scanner;

public class Main {
    public static boolean isCommonDivisor(int a, int b) {
        for (int i = a; i <= b; i++) {
            if (1920 % i == 0 && 2880 % i == 0) {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        if (isCommonDivisor(a, b)) {
            System.out.print(1);
        } else {
            System.out.print(0);
        }
    }
}
