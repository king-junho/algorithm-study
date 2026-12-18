import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[100];

        arr[0] = 1;
        arr[1] = sc.nextInt();
        int idx = 2;

        while (arr[idx - 1] <= 100) {
            arr[idx] = arr[idx - 1] + arr[idx - 2];
            idx++;
        }
        for (int i = 0; i < idx; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
