import java.io.*;
import java.util.*;

/**
 * DMakeTheFenceGreatAgain
 */
public class DMakeTheFenceGreatAgain {

     public static long dfs(int index, int prev, int n, int[][] A) {
        if(index == n) return 0;

        long res = Long.MAX_VALUE;

        for(int add = 0; add <= 2; add++) {
            if(index == 0 || A[index - 1][0] + prev != A[index][0] + add) {
                long cost = (long) add * A[index][1];
                res = Math.min(res, cost + dfs(index + 1, add, n, A));
            }
        }

        return res;
    }

    public static long solve(int[][] A, int n) {
        long[] dp = new long[3];

        for(int index = n - 1; index >= 0; index--) {
            long[] curr = new long[3];

            for(int prev = 0; prev < 3; prev++) {
                long res = Long.MAX_VALUE;

                for(int add = 0; add <= 2; add++) {
                    if(index == 0 || A[index - 1][0] + prev != A[index][0] + add) {
                        long cost = (long) add * A[index][1];
                        res = Math.min(res, cost + dp[add]);
                    }
                }

                curr[prev] = res;
            }

            dp = curr;
        }

        return dp[0];
    }

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();
        StringBuilder out = new StringBuilder();

        int t = fr.nextInt();

        while(t-- > 0) {
            int n = fr.nextInt();
            int[][] A = new int[n][2];

            for(int i = 0; i < n; i++) {
                int ai = fr.nextInt();
                int bi = fr.nextInt();

                A[i][0] = ai;
                A[i][1] = bi;
            }

            long res = solve(A, n);

            out.append(res + "\n");
        }

        System.out.println(out);
    }
}

class FastReader {
    private final InputStream in = System.in;
    private final byte[] buffer = new byte[1 << 16];
    private int ptr = 0, len = 0;

    private int read() throws IOException {
        if (ptr >= len) {
            len = in.read(buffer);
            ptr = 0;
            if (len <= 0)
                return -1;
        }
        return buffer[ptr++];
    }

    int nextInt() throws IOException {
        int c;
        while ((c = read()) <= ' ') {
            if (c == -1) return -1;
        }
        int sign = 1;
        if (c == '-') {
            sign = -1;
            c = read();
        }
        int num = 0;
        while (c > ' ') {
            num = num * 10 + (c - '0');
            c = read();
        }
        return num * sign;
    }

    long nextLong() throws IOException {
        int c;
        while ((c = read()) <= ' ') {
            if (c == -1) return -1;
        }
        int sign = 1;
        if (c == '-') {
            sign = -1;
            c = read();
        }
        long num = 0;
        while (c > ' ') {
            num = num * 10 + (c - '0');
            c = read();
        }
        return num * sign;
    }

    String next() throws IOException {
        int c;
        while ((c = read()) <= ' ') {
            if (c == -1) return null;
        }
        StringBuilder sb = new StringBuilder();
        while (c > ' ') {
            sb.append((char) c);
            c = read();
        }
        return sb.toString();
    }


    double nextDouble() throws IOException {
        int c;
        while ((c = read()) <= ' ') {
            if (c == -1) return -1;
        }
        int sign = 1;
        if (c == '-') {
            sign = -1;
            c = read();
        }
        double num = 0;
        while (c > ' ' && c != '.') {
            num = num * 10 + (c - '0');
            c = read();
        }
        if (c == '.') {
            double div = 10;
            while ((c = read()) > ' ') {
                num += (c - '0') / div;
                div *= 10;
            }
        }
        return num * sign;
    }
}