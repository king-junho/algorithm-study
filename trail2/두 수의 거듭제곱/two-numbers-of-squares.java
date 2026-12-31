import java.util.Scanner;

public class Main {
    public static double squareNumber(int a, int b) {
        return Math.pow(a, b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.print((int) squareNumber(a, b));
    }
}
