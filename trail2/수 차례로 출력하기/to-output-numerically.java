import java.util.Scanner;
public class Main {
    public static void ascPrint(int n) {
        if (n == 0)
            return;
        ascPrint(n - 1);
        System.out.print(n + " ");
    }
    public static void descPrint(int n) {
        if (n == 0)
            return;
        System.out.print(n + " ");
        descPrint(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        ascPrint(n);
        System.out.println();
        descPrint(n);
    }
}
