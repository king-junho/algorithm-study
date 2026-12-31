import java.util.Scanner;
public class Main {
    public static boolean isCase(int n) {
        if (n % 3 == 0) {
            return true;
        }

        while (n > 0) {
            int div = n % 10;
            if (div == 3 || div == 6 || div == 9) {
                return true;
            }
            n /= 10;
        }

        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int A = sc.nextInt();
        int B = sc.nextInt();
        int count = 0;

        for (int i = A; i <= B; i++) {
            if (isCase(i)) {
                count++;
            }
        }
        System.out.print(count);
    }
}
