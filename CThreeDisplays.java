import java.io.*;
import java.util.*;

/**
 * CThreeDisplays
 */
public class CThreeDisplays {

    public static long dfs(int index, int prev, int count, int n, long[] A, long[] B) {
        if (index == n) {
            return count == 3 ? 0 : Long.MAX_VALUE;
        }

        long skip = dfs(index + 1, prev, count, n, A, B);

        long take = Long.MAX_VALUE;
        if (prev == -1 || A[prev] < A[index]) {
            long curr = dfs(index + 1, index, count + 1, n, A, B);
            if (curr != Long.MAX_VALUE) {
                take = curr + B[index];
            }
        }

        return Math.min(skip, take);
    }

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();
        int n = fr.nextInt();

        long[] A = new long[n];
        for (int i = 0; i < n; i++)
            A[i] = fr.nextLong();

        long[] B = new long[n];
        for (int i = 0; i < n; i++)
            B[i] = fr.nextLong();

        long[][] dp = new long[n + 1][5];

        for (int prev = 0; prev <= n; prev++) {
            for (int count = 0; count <= 3; count++) {
                dp[prev][count] = (count == 3) ? 0 : Long.MAX_VALUE;
            }
        }

        for (int index = n - 1; index >= 0; index--) {
            for (int prev = -1; prev < index; prev++) {
                for (int count = 0; count <= 3; count++) {
                    if(count == 3) {
                        dp[prev + 1][count] = 0;
                        continue;
                    }

                    long skip = dp[prev + 1][count];

                    long take = Long.MAX_VALUE;
                    if (prev == -1 || A[prev] < A[index]) {
                        long curr = dp[index + 1][count + 1];
                        if (curr != Long.MAX_VALUE) {
                            take = curr + B[index];
                        }
                    }

                    dp[prev + 1][count] = Math.min(skip, take);
                }
            }
        }

        long res = dp[0][0];
        System.out.println(res == Long.MAX_VALUE ? -1 : res);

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
            if (c == -1)
                return -1;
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
            if (c == -1)
                return -1;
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
            if (c == -1)
                return null;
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
            if (c == -1)
                return -1;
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