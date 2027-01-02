import java.util.Scanner;
public class Main {
    public static int findMax(int[] arr, int idx, int max) {
        if (idx == arr.length) {
            return max;
        }

        return findMax(arr, idx + 1, Math.max(max, arr[idx]));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.print(findMax(arr, 0, Integer.MIN_VALUE));
    }
}
