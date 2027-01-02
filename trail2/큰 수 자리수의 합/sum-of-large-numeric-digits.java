import java.util.Scanner;
public class Main {
    public static int add(int n) {
        if (n < 10) {
            return n;
        }

        return (n % 10) + add(n / 10);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        System.out.print(add(a * b * c));
    }
}
