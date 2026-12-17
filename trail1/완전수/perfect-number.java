import java.util.Scanner;

public class Main {
    public static boolean isPerfect(int n) {
        int sum = 0;

        for (int i = 1; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                sum += i;
                if (i!=1 && i * i != n) {
                    sum += (n / i);
                }
            }
        }
        
        return n == sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int start = sc.nextInt();
        int end = sc.nextInt();
        int cnt = 0;

        for (int i = start; i <= end; i++) {
            if (isPerfect(i)) {
                cnt++;
            }
        }
        System.out.print(cnt);

    }
}
