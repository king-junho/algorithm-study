import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.next();
        char target = sc.next().charAt(0);

        int result = line.indexOf(target);

        if (result == -1) {
            System.out.print("No");
        } else {
            System.out.print(result);
        }
    }
}
