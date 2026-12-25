import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int length = 0;
        int n = Integer.parseInt(sc.nextLine());
        StringBuffer sb = new StringBuffer();

        for (int i = 0; i < n; i++) {
            String line = sc.next();
            for (int j = 0; j < line.length(); j++) {
                sb.append(line.charAt(j));
                length++;
                if (length == 5) {
                    sb.append("\n");
                    length = 0;
                }
            }
        }
        System.out.print(sb.toString());
    }
}
