import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;

        for (int i = 0; i < 2; i++) {
            String line = sc.nextLine();
            String n = "";
            for (int j = 0; j < line.length(); j++) {
                char c = line.charAt(j);
                if (Character.isDigit(c)) {
                    n += c;
                }
            }
            sum += Integer.parseInt(n);
        }
        System.out.print(sum);
    }
}
