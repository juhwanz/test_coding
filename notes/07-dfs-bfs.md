# 07 DFS · BFS

[← 목차](README.md) · 교재 [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) 09 · [3단계](https://app.notion.com/p/4236a9dfffa481a08827f029a4471207) 02 · 연습 `./drill graph-bfs` · `graph-dfs` · `grid-bfs`

## 한눈에

- 둘 다 **연결된 곳을 모두 방문**. 시간 O(V + E), 격자면 O(R × C)
- **BFS** = 큐, 가까운 순서로 퍼진다 → 간선 비용이 같을 때 **최단 거리**
- **DFS** = 재귀(스택), 끝까지 갔다 돌아온다 → 연결 요소, 경로 탐색, 백트래킹

## 언제 무엇을

| 답이 묻는 것 | 쓸 것 | 기록 |
| --- | --- | --- |
| 몇 덩어리? (영역·단지·네트워크 수) | DFS 또는 BFS | 시작할 때마다 `cnt++` |
| 덩어리 크기 | DFS 또는 BFS | 방문할 때마다 `size++` |
| **최소 몇 번 / 최단 거리** | **BFS** | **칸마다 `dist`** (다음 = 지금 + 1) |
| 간선 비용이 0과 1 | 0-1 BFS | [13 최단 경로](13-shortest-path.md) |
| 간선 비용이 제각각 | 다익스트라 | [13 최단 경로](13-shortest-path.md) |

## 템플릿 — 그래프 만들기 (인접 리스트)

```java
List<List<Integer>> adj = new ArrayList<>();
for (int i = 0; i <= N; i++) adj.add(new ArrayList<>());   // 정점이 1번부터면 N+1칸
for (int i = 0; i < M; i++) {
    st = new StringTokenizer(br.readLine());
    int u = Integer.parseInt(st.nextToken()), v = Integer.parseInt(st.nextToken());
    adj.get(u).add(v);
    adj.get(v).add(u);                                      // 방향 없으면 양쪽
}
// "작은 번호부터 방문"이면 각 리스트를 정렬: for (List<Integer> l : adj) Collections.sort(l);
```

## 템플릿 — BFS 거리

```java
int[] dist = new int[N + 1];
Arrays.fill(dist, -1);                 // -1 = 아직 안 감 (visited 겸용)
Queue<Integer> q = new ArrayDeque<>();
dist[start] = 0;
q.offer(start);
while (!q.isEmpty()) {
    int u = q.poll();
    for (int v : adj.get(u)) {
        if (dist[v] != -1) continue;
        dist[v] = dist[u] + 1;         // 넣을 때 방문 표시
        q.offer(v);
    }
}
```

## 템플릿 — 격자 BFS

```java
static int[] dr = {-1, 1, 0, 0};
static int[] dc = {0, 0, -1, 1};

int[][] dist = new int[R][C];
for (int[] row : dist) Arrays.fill(row, -1);
Queue<int[]> q = new ArrayDeque<>();
dist[sr][sc] = 0;
q.offer(new int[]{sr, sc});
while (!q.isEmpty()) {
    int[] cur = q.poll();
    for (int d = 0; d < 4; d++) {
        int nr = cur[0] + dr[d], nc = cur[1] + dc[d];
        if (nr < 0 || nr >= R || nc < 0 || nc >= C) continue;   // 범위 먼저
        if (grid[nr][nc] == '0' || dist[nr][nc] != -1) continue; // 벽 · 이미 감
        dist[nr][nc] = dist[cur[0]][cur[1]] + 1;
        q.offer(new int[]{nr, nc});
    }
}
// 도착 못 하면 dist[R-1][C-1] == -1
```

- 시작점이 여러 개(토마토): 처음에 **전부** 큐에 넣고 dist 0으로 시작 (멀티 소스 BFS)
- 상태가 더 있으면(벽 부순 횟수 등) `dist[r][c][상태]`로 차원을 늘린다

## 템플릿 — DFS 연결 요소

```java
static boolean[] visited;

static void dfs(int u) {
    visited[u] = true;                 // 들어오자마자 표시
    for (int v : adj.get(u)) {
        if (!visited[v]) dfs(v);       // 들어가기 전에 확인
    }
}

int cnt = 0;
for (int i = 1; i <= N; i++) {
    if (!visited[i]) { dfs(i); cnt++; }
}
```

인접 행렬(pg 43162 네트워크)이면 `for (int v = 0; v < n; v++) if (computers[u][v] == 1 && !visited[v]) dfs(v);`

## 함정

- BFS는 **큐에 넣을 때** 방문 표시. 꺼낼 때 하면 같은 칸이 여러 번 들어가 느려진다
- 거리는 `cnt` 하나로 못 센다. 큐에 여러 거리의 칸이 섞여 있다 → 칸마다 기록
- 격자는 범위 검사를 **배열 접근보다 먼저** (`nr < 0 ||` … 가 앞에)
- 행·열 순서: 입력이 `N M` = 세로 가로인지 확인. `grid[r][c]`
- DFS 재귀 깊이가 10만 가까이 되면 StackOverflow → BFS로, 또는 `new Thread(null, runnable, "", 1 << 26)`
- 시작 거리가 0인지 1인지 (미로 탐색은 시작 칸도 센다 → 답 + 1 또는 시작을 1로)

## 🔴 내가 틀린 것

- [boj 2178 미로 탐색](../stage1/day4/boj2178/): cnt 하나로 거리를 세려 함 → 칸마다 거리 (다음 = 지금 + 1). `board`에 덮어써도 되는 건 시작 거리 = 원래 값(1)일 때만
- [pg 43162 네트워크](../stage1/day4/pg43162/): DFS 들어가기 전 `!visited[i]` 확인이 없어 0→1→0… 무한 재귀. 이웃은 0번부터 n-1까지 전부

## 연습 문제

- stage2/A/u09: [boj 1260 DFS와 BFS](https://www.acmicpc.net/problem/1260) · [pg 1844 게임 맵 최단거리](https://school.programmers.co.kr/learn/courses/30/lessons/1844) · [boj 2606 바이러스](https://www.acmicpc.net/problem/2606) · [boj 2667 단지번호붙이기](https://www.acmicpc.net/problem/2667) · [boj 10026 적록색약](https://www.acmicpc.net/problem/10026) · [pg 43165 타겟 넘버](https://school.programmers.co.kr/learn/courses/30/lessons/43165) · [pg 86971 전력망을 둘로 나누기](https://school.programmers.co.kr/learn/courses/30/lessons/86971) · [pg 43163 단어 변환](https://school.programmers.co.kr/learn/courses/30/lessons/43163)
- stage3/u02: [boj 7569 토마토](https://www.acmicpc.net/problem/7569) · [boj 2206 벽 부수고 이동하기](https://www.acmicpc.net/problem/2206) · [boj 1697 숨바꼭질](https://www.acmicpc.net/problem/1697) · [pg 154538 숫자 변환하기](https://school.programmers.co.kr/learn/courses/30/lessons/154538) · [pg 159993 미로 탈출](https://school.programmers.co.kr/learn/courses/30/lessons/159993)

## 참고

- [cp-algorithms — BFS](https://cp-algorithms.com/graph/breadth-first-search.html) · [DFS](https://cp-algorithms.com/graph/depth-first-search.html)
- [USACO Guide — Intro to Graphs](https://usaco.guide/bronze/intro-graphs) · [Graph Traversal](https://usaco.guide/silver/graph-traversal) · [Flood Fill (격자)](https://usaco.guide/silver/flood-fill)
