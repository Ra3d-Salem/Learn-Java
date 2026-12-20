public class methods {
    public static void main(String[] args) {
        System.out.println("Hello World");
        sayHello();
        sayHello();
        int a = 2;
        int b = 6;
        System.out.println(a);

        calculate(a, b);
        a = calculate(a, b);
        System.out.println(a);

        int num = 5;
        num = cal(num);
        System.out.println(num);
    }

    public static int cal(int n) {
        n = n * 2;
        return n;
    }


    public static void sayHello() {
        System.out.println("Helle, My Name is Raad Salem");
    }


    public static int calculate(int a, int b) {
        a = 40;
        b = 70;
        return a;
    }
}
