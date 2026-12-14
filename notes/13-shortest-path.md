# 13 최단 경로 (다익스트라 · 플로이드 · 0-1 BFS)

[← 목차](README.md) · 교재 [2단계](https://app.notion.com/p/4236a9dfffa481ea8bfceed193b935e5) 16 · [3단계](https://app.notion.com/p/4236a9dfffa481a08827f029a4471207) 06·08 · 연습 `./drill dijkstra` · `floyd` · `zero-one-bfs`

## 한눈에

| 상황 | 알고리즘 | 복잡도 |
| --- | --- | --- |
| 간선 비용이 모두 같다 | BFS ([07](07-dfs-bfs.md)) | O(V + E) |
| 비용이 0 또는 1 | 0-1 BFS (덱) | O(V + E) |
| 비용이 양수, 시작점 하나 | **다익스트라** (힙) | O(E log V) |
| 모든 쌍, V ≤ 약 400 | **플로이드-워셜** | O(V³) |
| 음수 간선 | 벨만-포드 (코테에선 드묾) | O(VE) |

## 템플릿 — 다익스트라

```java
List<List<int[]>> adj = new ArrayList<>();          // adj.get(u): {v, w}
for (int i = 0; i <= N; i++) adj.add(new ArrayList<>());
// adj.get(u).add(new int[]{v, w});

long[] dist = new long[N + 1];
Arrays.fill(dist, Long.MAX_VALUE);
dist[s] = 0;
PriorityQueue<long[]> pq = new PriorityQueue<>((a, b) -> Long.compare(a[1], b[1])); // {정점, 거리}
pq.offer(new long[]{s, 0});
while (!pq.isEmpty()) {
    long[] cur = pq.poll();
    int u = (int) cur[0];
    if (cur[1] > dist[u]) continue;                  // 이미 더 짧게 확정됨 (낡은 항목)
    for (int[] e : adj.get(u)) {
        int v = e[0];
        long nd = dist[u] + e[1];
        if (nd < dist[v]) {
            dist[v] = nd;
            pq.offer(new long[]{v, nd});
        }
    }
}
// 못 가는 곳: dist[v] == Long.MAX_VALUE
```

## 템플릿 — 플로이드-워셜

```java
final int INF = 1_000_000_000;                       // INF + INF가 int를 넘지 않는 값
int[][] d = new int[N + 1][N + 1];
for (int[] row : d) Arrays.fill(row, INF);
for (int i = 1; i <= N; i++) d[i][i] = 0;
// 간선: d[u][v] = Math.min(d[u][v], w);   ← 같은 쌍에 간선이 여러 개일 수 있다

for (int k = 1; k <= N; k++)                         // 거쳐 가는 점 k가 가장 바깥
    for (int i = 1; i <= N; i++)
        for (int j = 1; j <= N; j++)
            if (d[i][k] + d[k][j] < d[i][j]) d[i][j] = d[i][k] + d[k][j];
```

## 템플릿 — 0-1 BFS

```java
int[] dist = new int[N];
Arrays.fill(dist, Integer.MAX_VALUE);
Deque<Integer> dq = new ArrayDeque<>();
dist[s] = 0;
dq.offer(s);
while (!dq.isEmpty()) {
    int u = dq.pollFirst();
    for (int[] e : adj.get(u)) {
        int v = e[0], w = e[1];
        if (dist[u] + w < dist[v]) {
            dist[v] = dist[u] + w;
            if (w == 0) dq.offerFirst(v);            // 비용 0은 앞에
            else dq.offerLast(v);                    // 비용 1은 뒤에
        }
    }
}
```

숨바꼭질 3(boj 13549): 순간이동(×2)은 비용 0, 걷기(±1)는 비용 1.

## 함정

- 다익스트라는 **음수 간선이 있으면 틀린다**
- `if (cur[1] > dist[u]) continue;`가 없으면 같은 정점을 여러 번 처리해서 느려진다
- 거리 합이 int를 넘을 수 있다 → long. 플로이드 INF는 `Integer.MAX_VALUE`가 아니라 10억 정도 (더하면 넘침)
- 플로이드는 **k가 가장 바깥** for
- 같은 두 정점 사이 간선이 여러 개면 가장 짧은 것만 (`Math.min`)
- "A → X → B 경유": 다익스트라를 A, X에서 각각 돌려 더한다. "모두가 X로 왔다 가기": 간선을 뒤집은 그래프에서 한 번 더

## 연습 문제

- stage2/B/u16: [boj 1753 최단경로](https://www.acmicpc.net/problem/1753) · [boj 1916 최소비용 구하기](https://www.acmicpc.net/problem/1916) · [boj 1238 파티](https://www.acmicpc.net/problem/1238) · [pg 12978 배달](https://school.programmers.co.kr/learn/courses/30/lessons/12978) · [pg 118669 등산코스 정하기](https://school.programmers.co.kr/learn/courses/30/lessons/118669)
- stage3/u06: [boj 11404 플로이드](https://www.acmicpc.net/problem/11404) · [boj 1504 특정한 최단 경로](https://www.acmicpc.net/problem/1504) · [pg 72413 합승 택시 요금](https://school.programmers.co.kr/learn/courses/30/lessons/72413) · [pg 49189 가장 먼 노드](https://school.programmers.co.kr/learn/courses/30/lessons/49189) · [pg 132266 부대복귀](https://school.programmers.co.kr/learn/courses/30/lessons/132266)
- stage3/u08: [boj 13549 숨바꼭질 3](https://www.acmicpc.net/problem/13549)

## 참고

- [cp-algorithms — Dijkstra on sparse graphs](https://cp-algorithms.com/graph/dijkstra_sparse.html) · [Floyd-Warshall](https://cp-algorithms.com/graph/all-pair-shortest-path-floyd-warshall.html) · [0-1 BFS](https://cp-algorithms.com/graph/01_bfs.html)
- [USACO Guide — Shortest Paths](https://usaco.guide/gold/shortest-paths)
