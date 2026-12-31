import java.util.Scanner;
public class Main {
    public static void add(int a, int b){
        System.out.printf("%d + %d = %d",a,b,a+b);
    }

    public static void sub(int a, int b){
        System.out.printf("%d - %d = %d",a,b,a-b);
    }

    public static void mul(int a, int b){
        System.out.printf("%d * %d = %d",a,b,a*b);
    }

    public static void div(int a, int b){
        System.out.printf("%d / %d = %d",a,b,a/b);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        char o = sc.next().charAt(0);
        int c = sc.nextInt();

        switch (o) {
            case '+':
            add(a,c);
                break;
            case '-':
            sub(a,c);
                break;
            case '*':
            mul(a,c);
                break;
            case '/':
            div(a,c);
                break;
            default:
            System.out.print("False");
                break;
        }
    }
}
