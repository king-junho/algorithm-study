import java.util.Scanner;

public class Main {
    public static final double FT = 30.48f;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();

        System.out.printf("%.1f", x * FT);
    }
}
