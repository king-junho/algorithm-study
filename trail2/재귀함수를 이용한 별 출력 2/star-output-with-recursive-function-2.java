import java.util.Scanner;
public class Main {
    public static void printStart(int n) {
        if (n == 0)
            return;
        for (int i = 0; i < n; i++) {
            System.out.print("* ");
        }
        System.out.println();
        printStart(n - 1);

        for (int i = 0; i < n; i++) {
            System.out.print("* ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        printStart(n);
    }
}
