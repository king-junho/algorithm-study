import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        boolean isTrue = false;

        int[] arr1 = new int[n];
        int[] arr2 = new int[m];

        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        for (int i = 0; i <= n - m; i++) {
            isTrue = true;
            for (int j = 0; j < m; j++) {
                if (arr1[i + j] != arr2[j]) {
                    isTrue = false;
                    break;
                }
            }

            if (isTrue) {
                break;
            }
        }

        if (isTrue) {
            System.out.print("Yes");
        } else {
            System.out.print("No");
        }
    }
}
