import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuffer sb = new StringBuffer();
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            sb.append(sc.nextLine());
        }
        System.out.print(sb.toString());
    }
}
