import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[100];
        int size = 0;

        while (true) {
            int n = sc.nextInt();

            if (n == 0) {
                break;
            }

            arr[size++] = n;
        }

        System.out.print(arr[size - 1] + arr[size - 2] + arr[size - 3]);
    }
}
