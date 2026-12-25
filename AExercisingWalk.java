import java.io.*;
import java.util.*;

/**
 * AExercisingWalk
 */
public class AExercisingWalk {

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();
        StringBuilder out = new StringBuilder();

        int t = fr.nextInt();

        while (t-- > 0) {
            int[] dir = new int[4];
            int[] A = new int[6];

            for (int i = 0; i < 4; i++) {
                dir[i] = fr.nextInt();
            }

            for (int i = 0; i < 6; i++) {
                A[i] = fr.nextInt();
            }

            int a = dir[0], b = dir[1];
            int c = dir[2], d = dir[3];

            int hori = Math.min(a, b);
            int ver = Math.min(c, d);

            dir[0] -= hori;
            dir[1] -= hori;
            dir[2] -= ver;
            dir[3] -= ver;

            int x = A[0], y = A[1];
            int x1 = A[2], y1 = A[3];
            int x2 = A[4], y2 = A[5];

            x -= dir[0];
            x += dir[1];

            y -= dir[2];
            y += dir[3];

            boolean ans = true;

            if (x < x1 || x > x2)
                ans = false;
            if (y < y1 || y > y2)
                ans = false;

            if (a + b > 0 && x1 == x2)
                ans = false;
            if (c + d > 0 && y1 == y2)
                ans = false;

            out.append(ans ? "Yes\n" : "No\n");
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