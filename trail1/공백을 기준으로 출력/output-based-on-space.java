import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine().replaceAll(" ", "");
        String s2 = sc.nextLine().replaceAll(" ", "");

        System.out.print(s1 + s2);
    }
}
