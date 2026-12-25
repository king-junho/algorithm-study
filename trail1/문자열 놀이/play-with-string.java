import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        Scanner sc = new Scanner(System.in);
        String line = st.nextToken();
        int n = Integer.parseInt(st.nextToken());

        for (int i = 0; i < n; i++) {
            st = new StringTokenizer(br.readLine());

            int cmd = Integer.parseInt(st.nextToken());
            switch (cmd) {
                case 1:
                    int firstIdx = Integer.parseInt(st.nextToken()) - 1;
                    int secondIdx = Integer.parseInt(st.nextToken()) - 1;
                    char[] arr = line.toCharArray();
                    char temp = arr[firstIdx];
                    arr[firstIdx] = arr[secondIdx];
                    arr[secondIdx] = temp;
                    line = String.valueOf(arr);
                    break;
                case 2:
                    char firstChar = st.nextToken().charAt(0);
                    char secondChar = st.nextToken().charAt(0);
                    line = line.replaceAll(String.valueOf(firstChar), String.valueOf(secondChar));
                    break;

            }
            System.out.println(line);
        }
    }
}
