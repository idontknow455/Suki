public class JavaBench {
    static long fib(long n) {
        return n < 2 ? n : fib(n - 1) + fib(n - 2);
    }
    public static void main(String[] args) {
        long acc = 0;
        for (int i = 0; i < 20; i++) acc += fib(40);
        System.out.println(acc);
    }
}
