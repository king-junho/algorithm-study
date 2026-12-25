import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String target = sc.nextLine();

        while (line.contains(target)) {
            int idx = line.indexOf(target);
            line = line.substring(0, idx) + line.substring(idx + target.length(), line.length());
        }
        System.out.print(line);
    }
}
