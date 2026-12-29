import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += sc.nextInt();
        }
        String result = String.valueOf(sum);
        System.out.print(result.substring(1, result.length()) + result.substring(0, 1));
    }
}
