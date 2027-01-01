import java.util.Scanner;
public class Main {
    public static boolean isPalindrome(String s) {
        StringBuffer sb = new StringBuffer(s);

        if (s.equals(sb.reverse().toString())) {
            return true;
        } else {
            return false;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();

        if (isPalindrome(input)) {
            System.out.print("Yes");
        } else {
            System.out.print("No");
        }
    }
}
