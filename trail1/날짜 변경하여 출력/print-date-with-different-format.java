import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        String[] input = line.split("\\.");

        System.out.printf("%d-%d-%d", Integer.parseInt(input[1]), Integer.parseInt(input[2]), Integer.parseInt(input[0]));
    }
}
