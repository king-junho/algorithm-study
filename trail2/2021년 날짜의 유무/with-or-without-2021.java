import java.util.Scanner;
public class Main {
    public static void correctDay(int month, int day) {
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (month > 12) {
            System.out.print("No");
            return;
        }

        if (days[month - 1] >= day) {
            System.out.print("Yes");
        } else {
            System.out.print("No");
        }

    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int d = sc.nextInt();

        correctDay(m, d);
    }
}
