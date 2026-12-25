import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        while (line.length() != 1) {
            int idx = Math.min(Integer.parseInt(sc.nextLine()), line.length());

            if (idx == line.length()) {
                line = line.substring(0, line.length() - 1);
            } else {
                line = (line.substring(0, idx) + line.substring(idx + 1, line.length()));
            }

            System.out.println(line);
        }
    }
}
