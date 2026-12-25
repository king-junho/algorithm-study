import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuffer sb = new StringBuffer();

        String line = sc.nextLine();
        char pastChar = line.charAt(0);
        int count = 1;

        for (int i = 1; i < line.length(); i++) {
            if (line.charAt(i) == pastChar) {
                count++;
            } else {
                sb.append(pastChar).append(count);
                pastChar = line.charAt(i);
                count = 1;
            }
        }
        sb.append(pastChar).append(count);
        System.out.println(sb.toString().length());
        System.out.println(sb.toString());
    }
}
