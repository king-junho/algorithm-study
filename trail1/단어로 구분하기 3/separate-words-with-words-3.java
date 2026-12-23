import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        String[] arg = line.split(" ");

        for (int i = arg.length - 1; i >= 0; i--) {
            System.out.println(arg[i]);
        }
    }
}
