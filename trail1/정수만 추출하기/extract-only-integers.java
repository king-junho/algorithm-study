import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;

        for (int i = 0; i < 2; i++) {
            String line = sc.next();
            String n = "";
            for (int j = 0; j < line.length(); j++) {
                if (!Character.isDigit(line.charAt(j))) {
                    break;
                }
                n += line.charAt(j);
            }
            sum += Integer.parseInt(n);
        }
        System.out.print(sum);
    }
}
