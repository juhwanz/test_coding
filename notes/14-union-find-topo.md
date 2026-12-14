# 14 유니온 파인드 · 크루스칼 · 위상 정렬

[← 목차](README.md) · 교재 [2단계](https://app.notion.com/p/4236a9dfffa481ea8bfceed193b935e5) 17·18 · 연습 `./drill union-find` · `topo-sort`

## 한눈에

- **유니온 파인드**: "같은 집합인가?"와 "두 집합 합치기"를 거의 O(1)에. 경로 압축 필수
- **크루스칼 (최소 스패닝 트리)**: 간선을 비용 순으로 정렬 → 사이클이 안 생기면(다른 집합이면) 고른다. O(E log E)
- **위상 정렬 (Kahn)**: 들어오는 간선(진입 차수)이 0인 것부터 큐로 꺼낸다. O(V + E)

## 언제 쓰나

| 문제 | 쓸 것 |
| --- | --- |
| 연결 여부를 계속 묻고, 간선이 계속 추가된다 | 유니온 파인드 |
| 모든 섬/도시를 **최소 비용으로 연결** | 크루스칼 |
| 무방향 그래프에 사이클이 있나 | 유니온 파인드 (이미 같은 집합인 두 점을 잇는 간선) |
| "A를 하려면 B를 먼저", 순서 정하기 | 위상 정렬 |
| 선행 작업 시간이 있는 최소 완료 시간 | 위상 정렬 + DP (`time[v] = max(time[u]) + cost[v]`) |
| 가능한 순서 중 번호가 작은 것 먼저 | 위상 정렬 + **PriorityQueue** |

## 템플릿 — 유니온 파인드

```java
static int[] parent;

static int find(int x) {
    if (parent[x] == x) return x;
    return parent[x] = find(parent[x]);   // 경로 압축
}

static boolean union(int a, int b) {
    a = find(a); b = find(b);
    if (a == b) return false;             // 이미 같은 집합 (사이클)
    parent[b] = a;
    return true;
}

parent = new int[N + 1];
for (int i = 0; i <= N; i++) parent[i] = i;  // 처음엔 자기 자신
```

## 템플릿 — 크루스칼

```java
// edges: {u, v, w}
Arrays.sort(edges, (a, b) -> Integer.compare(a[2], b[2]));
long total = 0;
int used = 0;
for (int[] e : edges) {
    if (union(e[0], e[1])) {
        total += e[2];
        if (++used == N - 1) break;       // 간선 N-1개면 끝
    }
}
```

## 템플릿 — 위상 정렬 (Kahn)

```java
List<List<Integer>> adj = new ArrayList<>();
for (int i = 0; i <= N; i++) adj.add(new ArrayList<>());
int[] indeg = new int[N + 1];
// 간선 u → v: adj.get(u).add(v); indeg[v]++;

Queue<Integer> q = new ArrayDeque<>();     // 작은 번호 먼저면 PriorityQueue
for (int i = 1; i <= N; i++) if (indeg[i] == 0) q.offer(i);
List<Integer> order = new ArrayList<>();
while (!q.isEmpty()) {
    int u = q.poll();
    order.add(u);
    for (int v : adj.get(u))
        if (--indeg[v] == 0) q.offer(v);
}
// order.size() < N 이면 사이클이 있다 (순서를 정할 수 없음)
```

## 함정

- `find` 없이 `parent[a] == parent[b]`로 비교하면 틀린다. 항상 `find(a) == find(b)`
- 경로 압축이 없으면 한쪽으로 긴 트리가 되어 O(N)씩 걸린다. 재귀 깊이가 걱정되면 반복문 버전이나 크기 기준 합치기(union by size)
- 위상 정렬은 **방향 그래프**에만. 진입 차수는 간선을 넣을 때 같이 센다
- MST 비용 합은 long일 수 있다

## 연습 문제

- stage2/B/u17: [boj 1717 집합의 표현](https://www.acmicpc.net/problem/1717) · [boj 1976 여행 가자](https://www.acmicpc.net/problem/1976) · [boj 1197 최소 스패닝 트리](https://www.acmicpc.net/problem/1197) · [pg 42861 섬 연결하기](https://school.programmers.co.kr/learn/courses/30/lessons/42861)
- stage2/B/u18: [boj 2252 줄 세우기](https://www.acmicpc.net/problem/2252) · [boj 1516 게임 개발](https://www.acmicpc.net/problem/1516) · [boj 1766 문제집](https://www.acmicpc.net/problem/1766) · [pg 49993 스킬트리](https://school.programmers.co.kr/learn/courses/30/lessons/49993) · [pg 49191 순위](https://school.programmers.co.kr/learn/courses/30/lessons/49191)
- stage3/u06: [boj 1922 네트워크 연결](https://www.acmicpc.net/problem/1922)

## 참고

- [cp-algorithms — Disjoint Set Union](https://cp-algorithms.com/data_structures/disjoint_set_union.html) · [Kruskal with DSU](https://cp-algorithms.com/graph/mst_kruskal_with_dsu.html) · [Topological sort](https://cp-algorithms.com/graph/topological-sort.html)
- [USACO Guide — DSU](https://usaco.guide/gold/dsu) · [Topological Sort](https://usaco.guide/gold/toposort)
