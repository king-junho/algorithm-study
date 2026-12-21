import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int minValue = Integer.MAX_VALUE;
        int maxValue = Integer.MIN_VALUE;

        for (int i = 0; i < 3; i++) {
            String s = sc.nextLine();
            minValue = Math.min(minValue, s.length());
            maxValue = Math.max(maxValue, s.length());
        }
        System.out.print(maxValue - minValue);
    }
}
