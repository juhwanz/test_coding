import java.util.*;

class Solution {
    boolean[] visited;

    public int solution(int n, int[][] computers) {
        visited = new boolean[n];
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, n, computers);
                cnt++;
            }
        }
        return cnt;
    }

    void dfs(int node, int n, int[][] computers) {
        visited[node] = true;                 // 들어오자마자 방문 표시
        for (int i = 0; i < n; i++) {
            if (computers[node][i] == 1 && !visited[i]) {
                dfs(i, n, computers);
            }
        }
    }
}
