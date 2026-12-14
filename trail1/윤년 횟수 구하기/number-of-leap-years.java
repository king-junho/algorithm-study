import java.util.Scanner;

public class Main {
    public static boolean isLeap(int year) {
        if (year % 4 == 0) {
            if (year % 100 == 0 && year % 400 != 0) {
                return false;
            }
            return true;
        } else {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year = sc.nextInt();
        int count = 0;
        for (int i = 1; i <= year; i++) {
            if (isLeap(i)) {
                count++;
            }
        }
        System.out.print(count);
    }
}
