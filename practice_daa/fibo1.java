import java.util.*;

public class fibo1 {

    static int recur(int n) {
        if (n <= 1) {
            return n;
        }
        return recur(n - 1) + recur(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter x: ");
        int n = sc.nextInt();
        System.out.println("fibo " + recur(n));
        sc.close();
    }
}
