import java.util.*;

class Solution {
    public int solution(int n, int[][] results) {
        List<Integer>[] win = new ArrayList[n + 1];
        List<Integer>[] lose = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            win[i] = new ArrayList<>();
            lose[i] = new ArrayList<>();
        }

        for (int[] res : results) {
            win[res[0]].add(res[1]);
            lose[res[1]].add(res[0]);
        }

        int answer = 0;
        for (int i = 1; i <= n; i++) {
            int winCnt = dfs(i, win, new boolean[n + 1]);
            int loseCnt = dfs(i, lose, new boolean[n + 1]);

            if (winCnt + loseCnt == n - 1) {
                answer++;
            }
        }

        return answer;
    }

    private int dfs(int cur, List<Integer>[] graph, boolean[] visited) {
        visited[cur] = true;
        int count = 0;

        for (int next : graph[cur]) {
            if (!visited[next]) {
                count += 1 + dfs(next, graph, visited);
            }
        }
        return count;
    }
}