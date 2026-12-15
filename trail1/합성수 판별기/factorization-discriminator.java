import java.util.Scanner;

public class Main {
    public static boolean isComposite(int n) {
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if (isComposite(n)) {
            System.out.print("C");
        } else {
            System.out.print("N");
        }
    }
}
