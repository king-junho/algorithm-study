import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        char firstChar = line.charAt(0);
        char secondChar = line.charAt(1);

        line = line.replaceAll(String.valueOf(secondChar), String.valueOf(firstChar));
        System.out.print(line);
    }
}
