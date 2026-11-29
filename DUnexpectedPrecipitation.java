import java.io.*;
import java.util.*;

/**
 * DUnexpectedPrecipitation
 */
public class DUnexpectedPrecipitation {

    /*

    public static int dfs(int index, int side, int n, int[] A, int[] B) {
        if(index == n) return 0;

        int skip = dfs(index + 1, side == 0 ? 1 : 0, n, A, B);
        int buy = dfs(index + 1, side, n, A, B);

        if(side == 0) {
            buy += A[index] - B[index];
            return Math.max(buy, skip);
        } else {
            buy += B[index] - A[index];
            return Math.min(buy, skip);
        }
    }

    */

    public static long solve(long[] A, long[] B) {
        int n = A.length;

        long[] dp = new long[2];

        for(int index = n - 1; index >= 0; index--) {
            long[] curr = new long[2];

            for(int side = 0; side < 2; side++) {
                long skip = dp[side == 0 ? 1 : 0];
                long buy = dp[side];

                if(side == 0) {
                    buy += A[index] - B[index];
                    curr[side] = Math.max(buy, skip);
                } else {
                    buy += B[index] - A[index];
                    curr[side] = Math.min(buy, skip);
                }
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
            long[] A = new long[n], B = new long[n];

            for(int i = 0; i < n; i++) A[i] = fr.nextLong();
            for(int i = 0; i < n; i++) B[i] = fr.nextLong();

            long res = solve(A, B);

            out.append(res > 0 ? "Sunny\n" : res < 0 ? "Aubrey\n" : "Draw\n");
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