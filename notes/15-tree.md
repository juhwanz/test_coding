# 15 트리 · 펜윅 트리 · 세그먼트 트리

[← 목차](README.md) · 교재 [2단계](https://app.notion.com/p/4236a9dfffa481ea8bfceed193b935e5) 15-B · [3단계](https://app.notion.com/p/4236a9dfffa481a08827f029a4471207) 08 · 연습 `./drill tree-order` · `fenwick`

## 한눈에

- 트리 = **사이클 없는 연결 그래프**. 정점 N개, 간선 N−1개. 두 점 사이 경로가 하나뿐
- 루트에서 DFS/BFS 한 번이면 부모·깊이·서브트리 크기를 다 구한다 → O(N)
- **펜윅 트리**: 값이 바뀌는 배열의 구간 합. 갱신·조회 모두 O(log N)

## 순회 (이진 트리)

| 순회 | 순서 | 쓰임 |
| --- | --- | --- |
| 전위 | 루트 → 왼쪽 → 오른쪽 | 트리 복사, 구조 출력 |
| 중위 | 왼쪽 → 루트 → 오른쪽 | 이진 탐색 트리면 정렬된 순서 |
| 후위 | 왼쪽 → 오른쪽 → 루트 | 자식 결과를 모아 부모 계산 (서브트리 합) |

```java
static int[] left, right;                 // 없으면 -1
static StringBuilder sb = new StringBuilder();

static void pre(int u)  { if (u == -1) return; sb.append(u); pre(left[u]); pre(right[u]); }
static void in(int u)   { if (u == -1) return; in(left[u]); sb.append(u); in(right[u]); }
static void post(int u) { if (u == -1) return; post(left[u]); post(right[u]); sb.append(u); }
```

boj 1991은 노드가 `'A'`~`'Z'` → `c - 'A'`로 번호, `.`이면 -1.

## 템플릿 — 부모 찾기 (일반 트리)

```java
int[] parent = new int[N + 1];
Queue<Integer> q = new ArrayDeque<>();
q.offer(1);
parent[1] = -1;                            // 루트 표시 (0이 아닌 값으로 방문 겸용)
while (!q.isEmpty()) {
    int u = q.poll();
    for (int v : adj.get(u)) {
        if (parent[v] != 0) continue;      // 이미 방문 (부모 쪽)
        parent[v] = u;
        q.offer(v);
    }
}
```

## 트리의 지름

아무 점에서 가장 먼 점 A를 찾고, A에서 가장 먼 점까지의 거리가 지름 (BFS/DFS 두 번).

## 템플릿 — 펜윅 트리 (1번부터)

```java
static long[] tree;                        // 크기 N + 1

static void update(int i, long delta) {    // a[i] += delta
    for (; i < tree.length; i += i & -i) tree[i] += delta;
}

static long sum(int i) {                   // a[1] + ... + a[i]
    long s = 0;
    for (; i > 0; i -= i & -i) s += tree[i];
    return s;
}
// 구간 [l, r] 합 = sum(r) - sum(l - 1)
// a[i]를 v로 "바꾸기"는 update(i, v - a[i]); a[i] = v;  (원래 배열을 따로 들고 있는다)
```

값이 안 바뀌면 그냥 [누적합](10-prefix-window.md)이 낫다.

## 템플릿 — 세그먼트 트리 (구간 최솟값, 점 갱신)

펜윅은 합에 강하고, **최솟값·최댓값**이나 더 복잡한 구간 계산은 세그먼트 트리. 갱신·질문 O(log N).

```java
static int[] seg;                           // 크기 4 * n, 노드 1이 루트, 자식은 2k · 2k+1

static void build(int[] a, int node, int l, int r) {
    if (l == r) { seg[node] = a[l]; return; }
    int m = (l + r) / 2;
    build(a, node * 2, l, m);
    build(a, node * 2 + 1, m + 1, r);
    seg[node] = Math.min(seg[node * 2], seg[node * 2 + 1]);
}

static void update(int node, int l, int r, int idx, int val) {   // a[idx] = val
    if (l == r) { seg[node] = val; return; }
    int m = (l + r) / 2;
    if (idx <= m) update(node * 2, l, m, idx, val);
    else update(node * 2 + 1, m + 1, r, idx, val);
    seg[node] = Math.min(seg[node * 2], seg[node * 2 + 1]);
}

static int query(int node, int l, int r, int ql, int qr) {      // min(a[ql..qr])
    if (qr < l || r < ql) return Integer.MAX_VALUE;              // 겹치지 않음 → 영향 없는 값
    if (ql <= l && r <= qr) return seg[node];                    // 완전히 포함
    int m = (l + r) / 2;
    return Math.min(query(node * 2, l, m, ql, qr), query(node * 2 + 1, m + 1, r, ql, qr));
}
// 사용: seg = new int[4 * n]; build(a, 1, 0, n - 1); query(1, 0, n - 1, ql, qr);
```

- 합으로 바꾸려면 `Math.min` → `+`, 영향 없는 값 `MAX_VALUE` → `0`
- 구간 전체에 +v 같은 **구간 갱신**이 많으면 lazy propagation (cp-algorithms 참고). 일반 코테에서는 드물다
- 연습: [boj 2357 최솟값과 최댓값](https://www.acmicpc.net/problem/2357)

## 함정

- 트리 입력이 "부모 자식"이 아니라 그냥 간선이면 **양방향**으로 넣고 루트에서 탐색
- 펜윅 인덱스는 **1부터**. 0을 넣으면 `i & -i == 0`이라 무한 반복
- 펜윅 "바꾸기"는 차이(delta)로 갱신
- 재귀 순회는 한쪽으로 긴 트리(깊이 10만)에서 StackOverflow 가능

## 연습 문제

- stage2/B/u15b: [boj 1991 트리 순회](https://www.acmicpc.net/problem/1991) · [boj 11725 트리의 부모 찾기](https://www.acmicpc.net/problem/11725) · [pg 77486 다단계 칫솔 판매](https://school.programmers.co.kr/learn/courses/30/lessons/77486)
- stage3/u06: [boj 1967 트리의 지름](https://www.acmicpc.net/problem/1967)
- stage3/u08: [boj 2042 구간 합 구하기](https://www.acmicpc.net/problem/2042)

## 참고

- [cp-algorithms — Fenwick Tree](https://cp-algorithms.com/data_structures/fenwick.html) · [Segment Tree](https://cp-algorithms.com/data_structures/segment_tree.html)
- [USACO Guide — Point Update Range Sum](https://usaco.guide/gold/PURS)
- [USACO Guide — Intro to Tree Algorithms](https://usaco.guide/silver/intro-tree)
