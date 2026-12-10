import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        String[] input = line.split("-");
        System.out.printf("%s-%s-%s", input[0], input[2], input[1]);
    }
}
