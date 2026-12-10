public class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 6;
        int c = 7;

        a = b = c;

        String result = String.format("%d %d %d", a, b, c);
        System.out.println(result);
    }
}
