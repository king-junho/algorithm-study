import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        StringBuffer sb = new StringBuffer();

        while (true) {
            String line = sc.nextLine();
            if (line.equals("0")) {
                break;
            }

            if (count % 2 == 0) {
                sb.append(line).append("\n");
            }
            count++;
        }
        System.out.println(count);
        System.out.print(sb.toString());
    }
}
