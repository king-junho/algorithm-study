import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int cnt = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print((cnt + 1) * 2 + " ");
                cnt = (cnt + 1) % 4;
            }
            System.out.println();
        }
    }
}
