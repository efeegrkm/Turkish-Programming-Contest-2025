package Questions;
import java.io.*;
import java.util.*;

public class Q6 {
    static class FastReader {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        String next() throws IOException {
            while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            return st.nextToken();
        }
        int nextInt() throws IOException { return Integer.parseInt(next()); }
    }

    public static void main(String[] args) throws IOException {
        FastReader fr = new FastReader();
        int N = fr.nextInt();
        int M = fr.nextInt();
        int A = fr.nextInt();
        int B = fr.nextInt();

        int[][] grid = new int[N][M];
        for (int i = 0; i < N; i++)
            for (int j = 0; j < M; j++)
                grid[i][j] = fr.nextInt();

        int[][] rowMax = new int[N][M - B + 1];
        for (int i = 0; i < N; i++) {
            Deque<Integer> dq = new ArrayDeque<>();
            for (int j = 0; j < M; j++) {
                while (!dq.isEmpty() && grid[i][dq.peekLast()] <= grid[i][j])
                    dq.pollLast();
                dq.addLast(j);
                if (dq.peekFirst() <= j - B) dq.pollFirst();
                if (j >= B - 1)
                    rowMax[i][j - B + 1] = grid[i][dq.peekFirst()];
            }
        }

        long sum = 0;
        for (int j = 0; j < M - B + 1; j++) {
            Deque<Integer> dq = new ArrayDeque<>();
            for (int i = 0; i < N; i++) {
                while (!dq.isEmpty() && rowMax[dq.peekLast()][j] <= rowMax[i][j])
                    dq.pollLast();
                dq.addLast(i);
                if (dq.peekFirst() <= i - A) dq.pollFirst();
                if (i >= A - 1)
                    sum += rowMax[dq.peekFirst()][j];
            }
        }

        System.out.println(sum);
    }
}


