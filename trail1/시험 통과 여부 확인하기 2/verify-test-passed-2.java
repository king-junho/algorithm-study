import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = 0; j < 4; j++) {
                sum += sc.nextInt();
            }

            if ((double) sum / 4 >= 60) {
                System.out.println("pass");
                count++;
            } else {
                System.out.println("fail");
            }
        }
        System.out.print(count);
    }
}
