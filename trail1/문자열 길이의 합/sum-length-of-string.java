import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        int totalLength = 0;
        int aCount = 0;

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            if (line.charAt(0) == 'a') {
                aCount++;
            }
            totalLength += line.length();
        }

        System.out.printf("%d %d", totalLength, aCount);
    }
}
