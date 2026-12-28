import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuffer sb;
        String line = sc.next();
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int cmd = sc.nextInt();

            switch (cmd) {
                case 1:
                    line = line.substring(1, line.length()) + line.substring(0, 1);
                    break;
                case 2:
                    line = line.substring(line.length() - 1, line.length()) + line.substring(0, line.length() - 1);
                    break;
                case 3:
                    sb = new StringBuffer(line);
                    line = sb.reverse().toString();
                    break;
            }
            System.out.println(line);
        }
    }
}
