import java.util.*;

public class fibo {

    static int iterative(int n) {
        if (n <= 1) {
            return n;
        }
        int prev = 0;
        int curr = 1;
        int next = 0;
        for (int i = 2; i <= n; i++) {
            next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.err.println("Enter x:");
        int n = sc.nextInt();
        System.out.println("Fibonacci of (" + n + ") is " + iterative(n));
        sc.close();
    }
}