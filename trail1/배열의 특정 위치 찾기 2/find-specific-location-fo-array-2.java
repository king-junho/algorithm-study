import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int odd_sum = 0;
        int even_sum = 0;

        for (int i = 0; i < 10; i++) {
            int n = sc.nextInt();
            if (i % 2 == 0) {
                even_sum += n;
            } else {
                odd_sum += n;
            }
        }
        System.out.print(Math.abs(even_sum - odd_sum));
    }
}
