import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] arg = new String[4];

        for (int i = 0; i < 4; i++) {
            arg[i] = sc.nextLine();
        }

        for (int i = 3; i >= 0; i--) {
            System.out.println(arg[i]);
        }
    }
}
