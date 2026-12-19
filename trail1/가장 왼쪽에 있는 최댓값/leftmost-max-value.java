import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int maxIdx = n;

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        while (maxIdx != 0) {
            int maxValue = 0;
            int len = maxIdx;

            for (int i = 0; i < len; i++) {
                if (maxValue < arr[i]) {
                    maxValue = arr[i];
                    maxIdx = i;
                }
            }
            System.out.print(maxIdx + 1 + " ");
        }

    }
}
