import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < q; i++) {
            int cmd = sc.nextInt();
            switch (cmd) {
                case 1:
                    int a = sc.nextInt();
                    System.out.println(arr[a - 1]);
                    break;
                case 2:
                    int b = sc.nextInt();
                    int idx = -1;

                    for (int j = 0; j < n; j++) {
                        if (b == arr[j]) {
                            idx = j;
                            break;
                        }
                    }
                    if (idx == -1) {
                        System.out.println(0);
                    } else {
                        System.out.println(idx + 1);
                    }

                    break;
                case 3:
                    int s = sc.nextInt();
                    int e = sc.nextInt();
                    for (int j = s - 1; j < e; j++) {
                        System.out.print(arr[j] + " ");
                    }
                    System.out.println();
                    break;
            }
        }

    }
}
