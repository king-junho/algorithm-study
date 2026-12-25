import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        if (line.contains("ee")) {
            System.out.print("Yes ");
        } else {
            System.out.print("No ");
        }

        if (line.contains("ab")) {
            System.out.print("Yes");
        } else {
            System.out.print("No");
        }
    }
}
