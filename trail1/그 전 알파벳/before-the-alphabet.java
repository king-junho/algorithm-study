import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char c = sc.next().charAt(0);
        int ascii = (c - 'a' - 1) < 0 ? 'a'+25 : 'a' + (c - 'a' - 1);

        System.out.print((char) ascii);
    }
}
