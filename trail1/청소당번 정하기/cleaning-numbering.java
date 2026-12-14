import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int classCount = 0;
        int corridorCount = 0;
        int toiletCount = 0;
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i % 12 == 0) {
                toiletCount++;
            } else if (i % 3 == 0) {
                corridorCount++;
            } else if (i % 2 == 0) {
                classCount++;
            }
        }
        System.out.printf("%d %d %d", classCount, corridorCount, toiletCount);
    }
}
