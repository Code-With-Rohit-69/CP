import java.io.*;
import java.util.*;

/**
 * COneStepShuffle
 */
public class COneStepShuffle {

    private static long INF = Long.MAX_VALUE;

    public static long dfs(int index, int prev, int n, int[] A) {
        if(index >= n) return 0L;

        long last = -1;

        if(prev == 0) {
            last = A[index - 1];
        } 
        else if(prev == 1) {
            last = A[index - 2];
        }

        long same = 0;

        if(prev == 2) {
            same = dfs(index + 1, 0, n, A);
        } else {
            same = Math.abs(last - A[index])
                + dfs(index + 1, 0, n, A);
        }

        long swap = Long.MAX_VALUE;

        if(index + 1 < n) {
            long cost = Math.abs(A[index + 1] - A[index]);

            if(prev != 2) {
                cost += Math.abs(last - A[index + 1]);
            }

            swap = cost + dfs(index + 2, 1, n, A);
        }

        return Math.min(same, swap);
    }

    public static long solve(int[] A) {
        int n = A.length;

        long[][] dp = new long[n + 1][3];

        for(int index = n - 1; index >= 0; index--) {
            for(int prev = 2; prev >= 0; prev--) {
                if(index == 0 && prev == 0) continue;
                if(index <= 1 && prev == 1) continue;

                long last = -1;

                if(prev == 0) {
                    last = A[index - 1];
                } 
                else if(prev == 1) {
                    last = A[index - 2];
                }

                long same = 0;

                if(prev == 2) {
                    same = dp[index + 1][0];
                } else {
                    same = Math.abs(last - A[index]) + dp[index + 1][0];
                }

                long swap = Long.MAX_VALUE;

                if(index + 1 < n) {
                    long cost = Math.abs(A[index + 1] - A[index]);

                    if(prev != 2) {
                        cost += Math.abs(last - A[index + 1]);
                    }

                    swap = cost + dp[index + 2][1];
                }

                dp[index][prev] = Math.min(same, swap);
            }
        }

        return dp[0][2];
    }

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();
        StringBuilder out = new StringBuilder();

        int t = fr.nextInt();

        while(t-- > 0) {
            int n = fr.nextInt();
            int[] A = new int[n];

            for(int i = 0; i < n; i++) A[i] = fr.nextInt();

            long res = solve(A);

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