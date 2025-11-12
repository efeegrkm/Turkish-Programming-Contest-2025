package Questions;
import java.io.*;
import java.util.*;

public class Q4 {
    static class FastReader {
        BufferedReader br;
        StringTokenizer st;
        FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }
        String next() {
            while (st == null || !st.hasMoreElements()) {
                try { st = new StringTokenizer(br.readLine()); }
                catch (IOException e) { e.printStackTrace(); }
            }
            return st.nextToken();
        }
        int nextInt() { return Integer.parseInt(next()); }
        long nextLong() { return Long.parseLong(next()); }
    }
    
    public static void main(String[] args) {
        FastReader sc = new FastReader();
        int n = sc.nextInt();
        long k = sc.nextLong();
        long[] banana = new long[n + 1];
        long[] pine = new long[n + 1];

        for (int i = 1; i <= n; i++) banana[i] = sc.nextLong();
        for (int i = 1; i <= n; i++) pine[i] = sc.nextLong();

        int i = 1, j = n;
        long best = 0;

        while (i <= n && j >= 0) {
            long cost = banana[i] + pine[j];
            if (cost <= k) {
                best = Math.max(best, (long) i + j);
                i++;
            } else {
                j--;
            }
        }
        System.out.println(best);
    }
}

