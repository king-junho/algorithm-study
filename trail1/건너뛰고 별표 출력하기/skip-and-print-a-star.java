import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int cnt = 1;

        for (int i = 0; i < 2 * n - 1; i++) {
            for (int j = 0; j < cnt; j++) {
                System.out.print("*");
            }

            if (i < n - 1) {
                cnt++;
            } else {
                cnt--;
            }
            
            System.out.println();
            System.out.println();
        }
    }
}
