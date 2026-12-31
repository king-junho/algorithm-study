import java.util.Scanner;
public class Main {
    public static boolean isLeapYear(int year) {
        if (year % 4 == 0) {
            if (year % 100 == 0 && year % 400 != 0) {
                return false;
            }

            return true;
        } else {
            return false;
        }
    }
    public static boolean existDay(int year, int month, int day) {
        int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        int[] leapDays = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        if (isLeapYear(year)) {
            if (leapDays[month - 1] >= day) {
                return true;
            } else {
                return false;
            }

        } else {
            if (days[month - 1] >= day) {
                return true;
            } else {
                return false;
            }
        }
    }
    public static void printSeason(int year, int month, int day) {
        if (!existDay(year, month, day)) {
            System.out.print(-1);
            return;
        }
        if (3 <= month && month <= 5) {
            System.out.print("Spring");
        } else if (6 <= month && month <= 8) {
            System.out.print("Summer");
        } else if (9 <= month && month <= 11) {
            System.out.print("Fall");
        } else {
            System.out.print("Winter");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int y = sc.nextInt();
        int m = sc.nextInt();
        int d = sc.nextInt();

        printSeason(y, m, d);
    }
}
