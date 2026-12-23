import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        String[] arg = new String[n];
        int count = 0;
        double sum = 0;

        for (int i = 0; i < n; i++) {
            arg[i] = sc.nextLine();
        }
        char target = sc.next().charAt(0);

        for (String s : arg) {
            if (s.charAt(0) == target) {
                count++;
                sum += s.length();
            }
        }
        System.out.printf("%d %.2f", count, sum / count);
    }
}
