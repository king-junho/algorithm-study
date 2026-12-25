import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String target = sc.nextLine();
        int count = 0;

        for (int i = 0; i < line.length() - 1; i++) {
            if (line.substring(i, i + 2).equals(target)) {
                count++;
            }
        }
        System.out.print(count);
    }
}
