import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String target = sc.next();
        int count = 0;

        for (int i = 0; i < n; i++) {
            String next = sc.next();
            if (next.equals(target)) {
                count++;
            }
        }
        System.out.print(count);
    }
}
