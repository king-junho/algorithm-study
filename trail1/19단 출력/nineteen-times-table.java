public class Main {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer();

        for (int i = 1; i <= 19; i++) {
            for (int j = 1; j <= 19; j++) {
                if (j % 2 != 0 && j != 19) {
                    sb.append(String.format("%d * %d = %d / ", i, j, i * j));
                } else {
                    sb.append(String.format("%d * %d = %d\n", i, j, i * j));
                }
            }
        }
        System.out.print(sb.toString());
    }
}
