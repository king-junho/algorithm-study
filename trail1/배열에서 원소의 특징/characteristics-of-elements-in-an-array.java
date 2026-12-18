import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        int idx = 0;

        for (int i = 0; i < 10; i++) {
            int n = sc.nextInt();

            if (n % 3 == 0) {
                idx = i - 1;
                break;
            }
            arr[i] = n;
        }
        System.out.print(arr[idx]);
    }
}
