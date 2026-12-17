import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = 0;

        for (int row = 0; row < n; row++) {
            if (row % 2 == 0) {
                for (int col = 0; col < n; col++) {
                    cnt++;
                    System.out.print(cnt + " ");
                }
            } else {
                for (int col = 0; col < n; col++) {
                    cnt += 2;
                    System.out.print(cnt + " ");
                }
            }
            System.out.println();
        }
    }
}
