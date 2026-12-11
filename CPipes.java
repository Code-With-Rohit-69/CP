import java.io.*;
import java.util.*;

/**
 * CPipes
 */
public class CPipes {

     public static boolean dfs(int i, int row, String[] s, int n) {
        if(i == n) {
            return row == 1;
        }

        char ch = s[row].charAt(i);

        if(ch <= '2') {
            return dfs(i + 1, row, s, n);
        } else {

            if(s[1 - row].charAt(i) >= '3') {
                return dfs(i + 1, 1 - row, s, n);
            }

            return false;
        }
    }

    public static boolean solve(String[] s, int n) {
        boolean[][] dp = new boolean[n + 1][3];

        for(int row = 0; row < 2; row++) {
            dp[n][row] = (row == 1);
        }

        for(int i = n - 1; i >= 0; i--) {
            for(int row = 0; row < 2; row++) {

                char ch = s[row].charAt(i);

                if(ch <= '2') {
                    dp[i][row] = dp[i + 1][row];
                } else {
                    if(s[1 - row].charAt(i) >= '3') {
                        dp[i][row] = dp[i + 1][1 - row];
                    } else {
                        dp[i][row] = false;
                    }
                }
            }
        }

        return dp[0][0];
    }

    public static void main(String[] args) throws IOException {

        FastReader sc = new FastReader();
        StringBuilder out = new StringBuilder();

        int t = sc.nextInt();

        while(t-- > 0) {

            int n = sc.nextInt();

            String[] s = new String[2];

            s[0] = sc.next();
            s[1] = sc.next();

            out.append(solve(s, n) ? "YES\n" : "NO\n");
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