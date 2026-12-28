import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String commands = sc.nextLine();

        for (int i = 0; i < commands.length(); i++) {
            char cmd = commands.charAt(i);

            switch (cmd) {
                case 'L':
                    line = line.substring(1, line.length()) + line.substring(0, 1);
                    break;
                case 'R':
                    line = line.substring(line.length() - 1, line.length()) + line.substring(0, line.length() - 1);
                    break;
            }
        }
        System.out.print(line);
    }
}
