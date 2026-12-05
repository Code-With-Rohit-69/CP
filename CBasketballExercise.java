import java.io.*;
import java.util.*;

/**
 * CBasketballExercise
 */
public class CBasketballExercise {

    public static long dfs(int i, int prev, int n, int[] A, int[] B) {
        if (i == n) return 0;

        long skip = dfs(i + 1, prev, n, A, B);

        long take = 0;

        if (prev != 1) {
            take = A[i] + dfs(i + 1, 1, n, A, B);
        }

        if (prev != 2) {
            take = Math.max(take, B[i] + dfs(i + 1, 2, n, A, B));
        }

        return Math.max(skip, take);
    }

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();
        PrintWriter out = new PrintWriter(System.out);

        int n = fr.nextInt();
        int[] A = new int[n];
        int[] B = new int[n];

        for(int i = 0; i < n; i++) A[i] = fr.nextInt();
        for(int i = 0; i < n; i++) B[i] = fr.nextInt();

        // long res = dfs(0, 0, n, A, B);
        // out.println(res);

        long[] dp = new long[3];

        for(int index = n - 1; index >= 0; index--) {
            long[] curr = new long[3];
            
            for(int prev = 0; prev < 3; prev++) {
                long skip = dp[prev];

                long take = 0;

                if (prev != 1) {
                    take = A[index] + dp[1];
                }

                if (prev != 2) {
                    take = Math.max(take, B[index] + dp[2]);
                }

                curr[prev] = Math.max(skip, take);
            }

            dp = curr;
        }

        out.println(dp[0]);

        out.flush();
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