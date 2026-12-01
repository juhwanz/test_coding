// 공통: 그래프 (인접 리스트)
List<Integer>[] graph = new ArrayList[n + 1];
for (int i = 1; i <= n; i++) graph[i] = new ArrayList<>();
graph[a].add(b); graph[b].add(a);   // 양방향

// 1. DFS (재귀)
static void dfs(int v) {
    visited[v] = true;
    for (int next : graph[v]) {
        if (!visited[next]) dfs(next);
    }
}

// 연결 요소 세기
int cnt = 0;
for (int i = 1; i <= n; i++) {
    if (!visited[i]) { dfs(i); cnt++; }
}

// 2. BFS (그래프, 거리)
int[] dist = new int[n + 1];
Arrays.fill(dist, -1);              // -1 = 아직 안 감
Queue<Integer> q = new ArrayDeque<>();
q.offer(start); dist[start] = 0;    // 넣을 때 방문 표시

while (!q.isEmpty()) {
    int v = q.poll();
    for (int next : graph[v]) {
        if (dist[next] != -1) continue;
        dist[next] = dist[v] + 1;
        q.offer(next);
    }
}

// 3. 격자 BFS
int[][] dist = new int[R][C];
for (int[] row : dist) Arrays.fill(row, -1);
Queue<int[]> q = new ArrayDeque<>();
q.offer(new int[]{sr, sc}); dist[sr][sc] = 0;

while (!q.isEmpty()) {
    int[] cur = q.poll();
    for (int d = 0; d < 4; d++) {
        int nr = cur[0] + dr[d], nc = cur[1] + dc[d];
        if (nr < 0 || nr >= R || nc < 0 || nc >= C) continue;  // 범위 밖
        if (grid[nr][nc] == 벽 || dist[nr][nc] != -1) continue; // 벽, 방문함
        dist[nr][nc] = dist[cur[0]][cur[1]] + 1;
        q.offer(new int[]{nr, nc});
    }
}
