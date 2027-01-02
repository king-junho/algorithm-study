import java.util.Scanner;

public class Main {
    public static int add(int n) {
        if (n <= 2) {
            return n;
        }

        return n + add(n - 2);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.print(add(n));
    }
}
