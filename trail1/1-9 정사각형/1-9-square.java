import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = 0;

        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                System.out.print(cnt + 1);
                cnt = (cnt + 1) % 9;
            }
            System.out.println();
        }
    }
}
