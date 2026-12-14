# 18 비트마스크 · 비트 DP

[← 목차](README.md) · 교재 [3단계](https://app.notion.com/p/4236a9dfffa481a08827f029a4471207) 07

## 한눈에

- 원소 N개(N ≤ 20 정도)의 **집합을 int 하나**로 나타낸다. i번 비트가 1이면 i번 원소 포함
- 집합 연산이 O(1): 넣기 `|`, 빼기 `& ~`, 있나 `&`
- **비트 DP**: `dp[방문한 집합][지금 위치]` → 외판원 순회 O(2ᴺ × N²), N ≤ 16

## 언제 쓰나

- N ≤ 20인데 "어떤 것들을 골랐는지"를 상태로 들고 다녀야 한다
- 부분집합 전부 확인 (for 한 줄로 2ᴺ개)
- "방문한 곳 집합 + 현재 위치"가 상태인 DP (외판원 순회, 모든 열쇠 모으기)

## 비트 연산 표

| 하고 싶은 것 | 코드 |
| --- | --- |
| i번 포함인가 | `(S & (1 << i)) != 0` |
| i번 넣기 | `S \|= 1 << i` |
| i번 빼기 | `S &= ~(1 << i)` |
| i번 뒤집기 | `S ^= 1 << i` |
| 전체 집합 (N개) | `(1 << N) - 1` |
| 원소 개수 | `Integer.bitCount(S)` |
| 가장 낮은 1 비트 | `S & -S` |
| 64개까지 | `long`과 `1L << i` (`1 << 40`은 틀린 값) |

## 템플릿 — 부분집합 전부

```java
for (int mask = 0; mask < (1 << n); mask++) {
    int sum = 0;
    for (int i = 0; i < n; i++)
        if ((mask & (1 << i)) != 0) sum += a[i];
    // mask == 0은 공집합 → "크기가 양수인 부분수열"이면 건너뛴다 (boj 1182)
}

// mask의 부분집합만 돌기 (공집합 제외)
for (int sub = mask; sub > 0; sub = (sub - 1) & mask) { ... }
```

## 템플릿 — 외판원 순회 (0번에서 출발해 모두 돌고 0번으로)

```java
final int INF = 1_000_000_000;
int[][] dp = new int[1 << n][n];             // dp[방문 집합][현재 도시] = 최소 비용
for (int[] row : dp) Arrays.fill(row, INF);
dp[1][0] = 0;                                // 0번만 방문, 0번에 있음

for (int mask = 1; mask < (1 << n); mask++) {
    if ((mask & 1) == 0) continue;           // 0번을 안 거친 상태는 없다
    for (int u = 0; u < n; u++) {
        if (dp[mask][u] == INF || (mask & (1 << u)) == 0) continue;
        for (int v = 0; v < n; v++) {
            if ((mask & (1 << v)) != 0 || W[u][v] == 0) continue;   // 이미 감 · 길 없음
            int next = mask | (1 << v);
            dp[next][v] = Math.min(dp[next][v], dp[mask][u] + W[u][v]);
        }
    }
}
int full = (1 << n) - 1, best = INF;
for (int u = 1; u < n; u++)
    if (dp[full][u] != INF && W[u][0] != 0)
        best = Math.min(best, dp[full][u] + W[u][0]);
```

메모리: `int[1 << 16][16]` = 약 100만 칸 = 4MB → 괜찮다.

## 함정

- 연산자 우선순위: `S & 1 << i == 0`은 `S & ((1 << i) == 0)`으로 읽힌다 → **괄호를 꼭** `(S & (1 << i)) != 0`
- `!= 0`으로 비교한다. `== 1`은 i가 0일 때만 맞다
- 31번 비트 이상은 `long`과 `1L`
- 외판원 순회: "길 없음"(W = 0) 확인. 마지막에 출발점으로 **돌아가는 길**도 있어야 한다
- 비트 DP 크기는 2ᴺ × N. N = 20이면 2,000만 칸 → int 80MB, 메모리 제한 확인

## 연습 문제

- stage3/u07: [boj 11723 집합](https://www.acmicpc.net/problem/11723) · [boj 1182 부분수열의 합](https://www.acmicpc.net/problem/1182) · [boj 2098 외판원 순회](https://www.acmicpc.net/problem/2098) · [pg 42890 후보키](https://school.programmers.co.kr/learn/courses/30/lessons/42890) (부분집합 + 최소성 검사)

## 참고

- [cp-algorithms — Bit manipulation](https://cp-algorithms.com/algebra/bit-manipulation.html) · [Enumerating submasks](https://cp-algorithms.com/algebra/all-submasks.html)
- [USACO Guide — Bitmask DP](https://usaco.guide/gold/dp-bitmasks)
- [Integer (bitCount, toBinaryString)](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Integer.html)
