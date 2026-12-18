import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        int n = sc.nextInt();
        int mul = 1;

        while (count != 2) {
            int result = n * mul;
            if (result % 5 == 0) {
                count++;
            }
            System.out.print(result + " ");
            mul++;
        }
    }
}
