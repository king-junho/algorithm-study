import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class Main {
    public static boolean is2More(String str) {
        List<Character> list = new ArrayList<>();

        for (int i = 0; i < str.length(); i++) {
            if (!list.contains(str.charAt(i))) {
                list.add(str.charAt(i));
            }

            if (list.size() >= 2) {
                return true;
            }
        }

        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.next();

        if (is2More(A)) {
            System.out.print("Yes");
        } else {
            System.out.print("No");
        }
    }
}
