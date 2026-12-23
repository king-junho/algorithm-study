import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] arg = new String[10];
        StringBuffer sb = new StringBuffer();

        for (int i = 0; i < 10; i++) {
            arg[i] = sc.nextLine();
        }
        char target = sc.next().charAt(0);

        for (int i = 0; i < 10; i++) {
            if (arg[i].charAt(arg[i].length() - 1) == target) {
                sb.append(arg[i]).append("\n");
            }
        }

        if (sb.length() == 0) {
            System.out.print("None");
        } else {
            System.out.print(sb.toString());
        }
    }
}
