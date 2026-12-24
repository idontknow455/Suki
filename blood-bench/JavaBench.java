public class JavaBench {
    static long fib(long n) {
        return n < 2 ? n : fib(n - 1) + fib(n - 2);
    }
    static long run(int n) {
        return n == 0 ? fib(40) : fib(40) + run(n - 1);
    }
    public static void main(String[] args) {
        System.out.println(run(4));
    }
}
