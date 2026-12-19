import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] arr = {'L', 'E', 'B', 'R', 'O', 'S'};
        int idx = -1;
        char target = sc.next().charAt(0);

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                idx = i;
                break;
            }
        }

        if (idx != -1) {
            System.out.print(idx);
        } else {
            System.out.print("None");
        }
    }
}
