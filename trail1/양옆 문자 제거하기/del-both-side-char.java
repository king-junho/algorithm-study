import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        System.out.print(line.substring(0, 1) + line.substring(2, line.length() - 2) + line.substring(line.length() - 1));
    }
}
