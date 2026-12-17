import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        for (int row = 1; row <= a; row++) {
            for (int col = 1; col <= b; col++) {
                System.out.print(row * col + " ");
            }
            System.out.println();
        }
    }
}
