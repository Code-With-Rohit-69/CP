import java.io.*;
import java.util.*;

/**
 * BKosharyIi
 */
public class BKosharyIi {

    /*
    public static boolean dfs(int x, int prev, int k) {
        if (x == 0) return k == 0;
        if (k == 0 || x < 0) return false;

        if(prev == 0) return dfs(x - 1, 1, k - 1) || dfs(x - 2, 2, k - 1) || dfs(x - 3, 3, k - 1);
        else if(prev == 1) return dfs(x - 2, 2, k - 1) || dfs(x - 3, 3, k - 1);
        else if(prev == 2) return dfs(x - 1, 1, k - 1) || dfs(x - 3, 3, k - 1);
        else return dfs(x - 1, 1, k - 1) || dfs(x - 2, 2, k - 1);
    }

    */

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();
        StringBuilder out = new StringBuilder();

        int t = fr.nextInt();

        while(t-- > 0) {
            int x = fr.nextInt(), k = fr.nextInt();

            int min = k + (k / 2);
            int max = 3 * k - (k / 2);

            out.append((x >= min && x <= max) ? "YES\n" : "NO\n");

            /*

            boolean[][][] dp = new boolean[x + 1][4][k + 1];
            for(int i = 0; i < 4; i++) dp[0][i][0] = true;

            for(int i = 1; i <= x; i++) {
                for(int j = 1; j <= k; j++) {
                    dp[i][0][j] = dp[i - 1][1][j - 1] || (i >= 2 && dp[i - 2][2][j - 1]) || (i >= 3 && dp[i - 3][3][j - 1]);
                    dp[i][1][j] = (i >= 2 && dp[i - 2][2][j - 1]) || (i >= 3 && dp[i - 3][3][j - 1]);
                    dp[i][2][j] = dp[i - 1][1][j - 1] || (i >= 3 && dp[i - 3][3][j - 1]);
                    dp[i][3][j] = dp[i - 1][1][j - 1] || (i >= 2 && dp[i - 2][2][j - 1]);
                }
            }

            out.append(dp[x][0][k] ? "YES\n" : "NO\n");

            */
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