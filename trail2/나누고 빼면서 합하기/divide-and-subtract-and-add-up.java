import java.util.Scanner;
public class Main {
    public static int add(int[] arr, int m) {
        int sum = arr[1];
        while (m != 1) {
            sum += arr[m];

            if (m % 2 == 0) {
                m /= 2;
            } else {
                m -= 1;
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] arr = new int[n + 1];
        for (int i = 1; i <= n; i++)
            arr[i] = sc.nextInt();

        int result = add(arr, m);
        System.out.print(result);
    }
}
