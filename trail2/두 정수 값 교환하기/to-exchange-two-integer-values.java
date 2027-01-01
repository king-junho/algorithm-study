import java.util.Scanner;

public class Main {
    public static void swap(int a, int b) {
        System.out.printf("%d %d", b, a);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        swap(n, m);
    }
}
