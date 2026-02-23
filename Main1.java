import java.util.Arrays;
import java.util.Scanner;

public class Main1 {
    static final int N = 2000009;
    static int[] f = new int[N];
    static int n;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Arrays.fill(f, Integer.MAX_VALUE);
        n = sc.nextInt();
        f[0] = 0;

        int len = 0;
        for (int i = 1; i <= n; i++) {
            int x = sc.nextInt();
            if (x > f[len]) {
                f[++len] = x;
            } else {
                int l = 1, r = len, mid, pos = 0;
                while (l <= r) {
                    mid = (l + r) >> 1;
                    if (f[mid] >= x) {
                        pos = mid;
                        r = mid - 1;
                    } else {
                        l = mid + 1;
                    }
                }
                f[pos] = Math.min(f[pos], x);
            }
        }

        System.out.println(len);

        sc.close();
    }
}
