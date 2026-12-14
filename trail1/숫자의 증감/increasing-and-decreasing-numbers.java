import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        char type = st.nextToken().charAt(0);
        int n = Integer.parseInt(st.nextToken());

        switch (type) {
            case 'A':
                for (int i = 1; i <= n; i++) {
                    System.out.print(i + " ");
                }
                break;
            case 'D':
                for (int i = n; i >= 1; i--) {
                    System.out.print(i + " ");
                }
        }
    }
}
