import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String target = sc.nextLine();
        boolean isPossible = false;

        for (int i = 1; i < line.length(); i++) {
            String result = line.substring(line.length() - i, line.length()) + line.substring(0, line.length() - i);

            if (result.equals(target)) {
                System.out.print(i);
                isPossible = true;
                break;
            }
        }
        if (!isPossible) {
            System.out.print(-1);
        }
    }
}
