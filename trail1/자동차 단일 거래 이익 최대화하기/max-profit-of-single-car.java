import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] price = new int[n];
        int maxValue = 0;

        for (int i = 0; i < n; i++) {
            price[i] = sc.nextInt();
        }

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (maxValue < price[j] - price[i]) {
                    maxValue = price[j] - price[i];
                }
            }
        }
        System.out.print(maxValue);
    }
}
