import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] count = new int[4];

        for (int i = 0; i < 3; i++) {
            char infect = sc.next().charAt(0);
            int temperature = sc.nextInt();

            if (infect == 'Y') {
                if (temperature >= 37) {
                    count[0]++;
                } else {
                    count[2]++;
                }
            } else {
                if (temperature >= 37) {
                    count[1]++;
                } else {
                    count[3]++;
                }
            }
        }

        for (int i = 0; i < 4; i++) {
            System.out.print(count[i] + " ");
        }

        if (count[0] >= 2) {
            System.out.print("E");
        }
    }
}
