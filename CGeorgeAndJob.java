import java.io.*;
import java.util.*;

/**
 * CGeorgeAndJob
 */
public class CGeorgeAndJob {

    public static long dfs(int index, int k, int n, int m, long[] P) {
        if(k == 0) return 0L;
        if(index + m > n) return Long.MIN_VALUE;

        long skip = dfs(index + 1, k, n, m, P);

        long take = dfs(index + m, k - 1, n, m, P) + P[index];

        return Math.max(skip, take);
    }

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();
        int n = fr.nextInt(), m = fr.nextInt(), k = fr.nextInt();
        int[] A = new int[n];
        for(int i = 0; i < n; i++) A[i] = fr.nextInt();

        long[] P = new long[n];
        Arrays.fill(P, -1);

        for(int i = 0; i + m <= n; i++) {
            long sum = 0;
            for(int j = i; j < i + m; j++) {
                sum += A[j];
            }
            P[i] = sum;
        }

        long[][] dp = new long[n + 1][k + 1];

        for(int index = n - 1; index >= 0; index--) {
            for(int rem = 1; rem <= k; rem++) {
                long skip = dp[index + 1][rem];
                long take = Long.MIN_VALUE;
                if(index + m <= n) {
                    take = dp[index + m][rem - 1] + P[index];
                }
                dp[index][rem] = Math.max(skip, take);
            }
        }

        System.out.println(dp[0][k]);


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