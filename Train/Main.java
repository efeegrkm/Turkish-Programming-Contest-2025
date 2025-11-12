import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        FastReader fr = new FastReader();
        int n = fr.nextInt();
        // Coordinates are 1-based in input -> convert to 0-based
        int frRow = fr.nextInt() - 1;
        int frCol = fr.nextInt() - 1;
        int wrRow = fr.nextInt() - 1;
        int wrCol = fr.nextInt() - 1;

        int[][] map = new int[n][n];
        for (int i = 0; i < n; i++) {
            String s = fr.next(); // reads the row string like "11110"
            for (int j = 0; j < n; j++) {
                map[i][j] = s.charAt(j) - '0';
            }
        }

        // BFS to collect Fred's component
        boolean[][] visited = new boolean[n][n];
        List<int[]> fredCells = bfsCollect(map, visited, frRow, frCol, n);

        // If Wilma already visited in fred's BFS => same component => cost 0
        if (visited[wrRow][wrCol]) {
            System.out.println(0);
            return;
        }

        // Otherwise collect Wilma's component (use separate BFS but same visited array is fine,
        // we only need component cells; we don't need to preserve visited for Fred's component)
        boolean[][] visited2 = new boolean[n][n];
        List<int[]> wilmaCells = bfsCollect(map, visited2, wrRow, wrCol, n);

        // compute minimal squared euclidean distance between any cell in fredCells and any in wilmaCells
        int minCost = Integer.MAX_VALUE;
        for (int[] a : fredCells) {
            for (int[] b : wilmaCells) {
                int dr = a[0] - b[0];
                int dc = a[1] - b[1];
                int cost = dr * dr + dc * dc;
                if (cost < minCost) minCost = cost;
            }
        }

        System.out.println(minCost);
    }

    // BFS that starts from (sr, sc) and returns list of all land cells in that connected component.
    // Also marks visited array for those cells.
    static List<int[]> bfsCollect(int[][] map, boolean[][] visited, int sr, int sc, int n) {
        List<int[]> comp = new ArrayList<>();
        if (sr < 0 || sr >= n || sc < 0 || sc >= n) return comp;
        if (map[sr][sc] != 1) return comp;

        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        Deque<int[]> q = new ArrayDeque<>();
        q.add(new int[]{sr, sc});
        visited[sr][sc] = true;

        while (!q.isEmpty()) {
            int[] cur = q.poll();
            int r = cur[0], c = cur[1];
            comp.add(new int[]{r, c});
            for (int k = 0; k < 4; k++) {
                int nr = r + dr[k];
                int nc = c + dc[k];
                if (nr >= 0 && nr < n && nc >= 0 && nc < n && !visited[nr][nc] && map[nr][nc] == 1) {
                    visited[nr][nc] = true;
                    q.add(new int[]{nr, nc});
                }
            }
        }
        return comp;
    }

    // FastReader (BufferedReader + StringTokenizer)
    static class FastReader {
        BufferedReader br;
        StringTokenizer st;

        FastReader() {
            br = new BufferedReader(new InputStreamReader(System.in));
        }

        String next() {
            while (st == null || !st.hasMoreElements()) {
                try {
                    String line = br.readLine();
                    if (line == null) return null;
                    st = new StringTokenizer(line);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
            return st.nextToken();
        }

        int nextInt() { return Integer.parseInt(next()); }
    }
}
