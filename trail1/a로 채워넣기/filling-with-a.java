import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();
        char[] arr = line.toCharArray();
        arr[1] = 'a';
        arr[line.length() - 2] = 'a';

        System.out.print(String.valueOf(arr));
    }
}
