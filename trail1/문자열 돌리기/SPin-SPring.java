import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        for (int i = 0; i <= line.length(); i++) {
            System.out.println(line);
            line = line.substring(line.length() - 1, line.length()) + line.substring(0, line.length() - 1);
        }
    }
}
