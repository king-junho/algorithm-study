import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.PriorityQueue;
import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] count = new int[1001];
        int n = sc.nextInt();
        boolean isExist = false;

        for (int i = 0; i < n; i++) {
            count[sc.nextInt()]++;
        }

        for (int i = 1000; i >= 0; i--) {
            if (count[i] == 1) {
                System.out.print(i);
                isExist = true;
                break;
            }
        }

        if (!isExist) {
            System.out.print(-1);
        }
    }
}
