import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        int n = sc.nextInt();

        for (int i = line.length() - 1; i >= Math.max(0, line.length() - n); i--) {
            System.out.print(line.charAt(i));
        }
    }
}
