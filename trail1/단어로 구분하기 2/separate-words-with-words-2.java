import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] arg;
        String line = sc.nextLine();

        arg = line.split(" ");

        for (int i = 0; i < arg.length; i++) {
            if (i % 2 == 0) {
                System.out.println(arg[i]);
            }
        }
    }
}
