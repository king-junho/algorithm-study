import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        int aCount = 0;

        for (int i = 0; i < 3; i++) {
            st = new StringTokenizer(br.readLine());
            char symptom = st.nextToken().charAt(0);
            int temperature = Integer.parseInt(st.nextToken());

            if (symptom == 'Y' && temperature >= 37) {
                aCount++;
            }
        }

        if (aCount >= 2) {
            System.out.println("E");
        } else {
            System.out.println("N");
        }
    }
}
