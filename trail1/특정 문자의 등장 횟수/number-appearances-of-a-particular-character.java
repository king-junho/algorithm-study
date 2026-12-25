import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int eeCount = 0;
        int ebCount = 0;

        String line = sc.nextLine();
        for (int i = 0; i < line.length() - 1; i++) {
            if (line.charAt(i) == 'e' && line.charAt(i + 1) == 'e') {
                eeCount++;
            }

            if (line.charAt(i) == 'e' && line.charAt(i + 1) == 'b') {
                ebCount++;
            }
        }
        System.out.printf("%d %d", eeCount, ebCount);
    }
}
