import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int a_age = Integer.parseInt(st.nextToken());
        char a_gender = st.nextToken().charAt(0);

        st = new StringTokenizer(br.readLine());
        int b_age = Integer.parseInt(st.nextToken());
        char b_gender = st.nextToken().charAt(0);

        if ((a_age >= 19 && a_gender == 'M') || (b_age >= 19 && b_gender == 'M')) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }

    }
}
