import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] arg = {"apple", "banana", "grape", "blueberry", "orange"};
        char c = sc.next().charAt(0);
        int count = 0;

        for (String s : arg) {
            if (s.charAt(2) == c || s.charAt(3) == c) {
                System.out.println(s);
                count++;
            }
        }
        System.out.print(count);

    }
}
