package fpoly;

public class MathUtils {

    /** Tra ve true neu n la so nguyen to. */
    public boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    /** Tra ve so lon nhat trong 3 so. */
    public int max(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }
}
