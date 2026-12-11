import java.io.*;
import java.util.*;

/**
 * DDistinctCharactersQueries
 */
public class DDistinctCharactersQueries {

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();
        StringBuilder out = new StringBuilder();

        String s = fr.next();
        int Q = fr.nextInt();

        ST obj = new ST(s.length());
        obj.build(0, 0, s.length() - 1, s);

        while(Q-- > 0) {
            int oper = fr.nextInt();
            if(oper == 1) {
                int pos = fr.nextInt() - 1;
                char c = fr.next().charAt(0);
                obj.update(0, 0, s.length() - 1, pos, c);
            } else {
                int left = fr.nextInt() - 1;
                int right = fr.nextInt() - 1;

                int res = obj.query(0, 0, s.length() - 1, left, right);
                out.append(Integer.bitCount(res) + "\n");
            }
        }

        System.out.println(out);        
    }
}

class ST {
    int[] tree;

    public ST(int n) {
        tree = new int[4 * n];
    }

    public void build(int index, int i, int j, String s) {
        if(i == j) {
            tree[index] = 1 << (s.charAt(i) - 'a');
            return;
        }

        int mid = i + (j - i) / 2;

        build(2 * index + 1, i, mid, s);
        build(2 * index + 2, mid + 1, j, s);

        tree[index] = tree[2 * index + 1] | tree[2 * index + 2];
    }

    public void update(int index, int i, int j, int idx, char ch) {
        if(i == j) {
            tree[index] = 1 << (ch - 'a');
            return;
        }

        int mid = i + (j - i) / 2;

        if(idx <= mid)
            update(2 * index + 1, i, mid, idx, ch);
        else
            update(2 * index + 2, mid + 1, j, idx, ch);

        tree[index] = tree[2 * index + 1] | tree[2 * index + 2];
    }

    public int query(int index, int i, int j, int l, int r) {
        if(j < l || i > r) return 0;
        if(i >= l && j <= r) return tree[index];

        int mid = i + (j - i) / 2;

        return query(2 * index + 1, i, mid, l, r) | query(2 * index + 2, mid + 1, j, l, r);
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