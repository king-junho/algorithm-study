import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        line = line.substring(1, line.length()) + line.substring(0, 1);

        System.out.print(line);
    }
}
