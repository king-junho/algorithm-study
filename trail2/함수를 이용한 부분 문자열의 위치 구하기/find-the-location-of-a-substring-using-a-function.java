import java.util.Scanner;
public class Main {
    public static boolean isCorrect(int idx, String text, String target) {
        for (int i = 0; i < target.length(); i++) {
            if (!(text.charAt(idx + i) == target.charAt(i))) {
                return false;
            }
        }

        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = sc.next();
        String pattern = sc.next();
        int result = -1;

        for (int i = 0; i <= text.length() - pattern.length(); i++) {
            if (isCorrect(i, text, pattern)) {
                result = i;
                break;
            }
        }
        System.out.print(result);
    }
}
