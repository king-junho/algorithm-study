import java.util.Scanner;
public class Main {
    public static void contain(int[] a, int[] b) {
        boolean isContain;
        for (int i = 0; i <= a.length - b.length; i++) {
            isContain = true;
            for (int j = 0; j < b.length; j++) {
                if (a[i + j] != b[j]) {
                    isContain = false;
                    break;
                }
            }
            if (isContain) {
                System.out.print("Yes");
                return;
            }
        }
        System.out.print("No");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int[] a = new int[n1];
        int[] b = new int[n2];
        for (int i = 0; i < n1; i++)
            a[i] = sc.nextInt();
        for (int i = 0; i < n2; i++)
            b[i] = sc.nextInt();

        contain(a, b);
    }
}
