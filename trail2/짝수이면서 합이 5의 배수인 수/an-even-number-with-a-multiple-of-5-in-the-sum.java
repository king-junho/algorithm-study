import java.util.Scanner;
public class Main {
    public static boolean isMulti5(int n) {
        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        if (sum % 5 == 0) {
            return true;
        } else {
            return false;
        }
    }
    public static String findCase(int n) {
        if (n % 2 == 0 && isMulti5(n)) {
            return "Yes";
        }
        return "No";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.print(findCase(n));
    }
}
