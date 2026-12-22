public class countDown {
    public static void main(String[] args) {
        int n = 5;
        count(n);
        System.out.println(n);
    }

    public static void count(int n) {
        if (n == 0) {
            System.out.println("Gooooooooooo!");
            return;
        }
        count(n - 1);
    }
}
