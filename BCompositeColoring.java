import java.io.*;
import java.util.*;

/**
 * BCompositeColoring
 */
public class BCompositeColoring {

    public static void seive(boolean[] prime) {
        int max = 1001;

        Arrays.fill(prime, true);
        prime[0] = prime[1] = false;

        for(int i = 2; i * i < max; i += 1) {
            if(prime[i]) {
                for(int j = i * i; j < max; j += i) {
                    prime[j] = false;
                }
            }
        }
    }

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();
        StringBuilder out = new StringBuilder();

        boolean[] prime = new boolean[1001];
        seive(prime);

        int[] colors = new int[1001];
        int count = 0;

        for(int i = 2; i <= 1000; i++) {
            if(prime[i]) {
                count++;
                for(int j = i; j <= 1000; j += i) {
                    if(colors[j] == 0) {
                        colors[j] = count;
                    }
                }
            }
        }

        int t = fr.nextInt();

        while(t-- > 0) {
            int n = fr.nextInt();
            int[] A = new int[n];

            for(int i = 0; i < n; i++) A[i] = fr.nextInt();

             HashSet<Integer> set = new HashSet<>();

            for(int i = 0; i < n; i++) {
                set.add(colors[A[i]]);
            }

            int m = set.size();
            out.append(m).append("\n");

            HashMap<Integer, Integer> map = new HashMap<>();
            int id = 1;

            for(int i = 0; i < n; i++) {
                int color = colors[A[i]];

                if(!map.containsKey(color)) {
                    map.put(color, id++);
                }

                out.append(map.get(color)).append(" ");
            }

            out.append("\n");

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