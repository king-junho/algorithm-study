import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            String line = sc.nextLine();

            if (line.equals("END")) {
                break;
            }
            StringBuffer sb = new StringBuffer();
            sb.append(line);
            sb.reverse();
            System.out.println(sb.toString());
        }
    }
}
