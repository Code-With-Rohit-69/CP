import java.io.*;
import java.util.*;

/**
 * CTediousProblem
 */
public class CTediousProblem {

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();
        StringBuilder out = new StringBuilder();

        int t = fr.nextInt();

        while (t-- > 0) {
            int n = fr.nextInt();
            int k = fr.nextInt();
            StringBuilder sb = new StringBuilder();

            int[] A = new int[n];

            for (int i = 0; i < n; i++) {
                A[i] = fr.nextInt();
            }

            int i = 1;
            long prev = 0L + A[0];
            sb.append("-");

            while (i < n) {
                int curr = A[i];
                long add = (long) curr + k;
                long mul = (long) curr * k;

                if (curr >= prev) {
                    sb.append("-");
                    prev = curr;
                } else if (add >= prev && mul >= prev) {
                    if (add <= mul) {
                        sb.append("+");
                        prev = add;
                    } else {
                        sb.append("*");
                        prev = mul;
                    }
                } else if (add >= prev) {
                    sb.append("+");
                    prev = add;
                } else if (mul >= prev) {
                    sb.append("*");
                    prev = mul;
                } else
                    break;

                i += 1;
            }

            if (i < n) {
                out.append("-1");
            } else {
                out.append(sb);
            }

            out.append("\n");
        }

        System.out.print(out);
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