import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        StringBuffer sb = new StringBuffer();

        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                sb.append((char) (c - 'A' + 'a'));
            } else if (c >= 'a' && c <= 'z') {
                sb.append(c);
            } else if (Character.isDigit(c)) {
                sb.append(c);
            }
        }
        System.out.print(sb.toString());
    }
}
