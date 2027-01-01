import java.util.Scanner;
class Parameter {
    int a;
    int b;

    public Parameter(int a, int b) {
        this.a = a;
        this.b = b;
    }
}

public class Main {
    public static void change(Parameter p) {
        if (p.a == Math.min(p.a, p.b)) {
            p.a += 10;
            p.b *= 2;
        } else {
            p.a *= 2;
            p.b += 10;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        Parameter p = new Parameter(a, b);
        change(p);

        System.out.printf("%d %d", p.a, p.b);
    }
}
