# 10 누적합 · 슬라이딩 윈도우 · 투 포인터

[← 목차](README.md) · 교재 [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) 13·14 · 연습 `./drill prefix-sum` · `window` · `shortest-window`

## 한눈에

- **누적합**: O(N)으로 한 번 만들어 두면 구간 합을 O(1)에. 구간 질문이 많을 때
- **슬라이딩 윈도우**: 길이 K인 구간을 한 칸씩 밀며 "들어온 것 더하고 나간 것 빼기"
- **투 포인터**: 길이가 정해지지 않은 연속 구간. 오른쪽을 늘리고, 조건이 넘치면 왼쪽을 줄인다. O(N)

## 언제 무엇을

| 문제 | 쓸 것 |
| --- | --- |
| 구간 [i, j] 합을 M번 물어본다 | 누적합 |
| 2차원 직사각형 합을 여러 번 | 2차원 누적합 |
| 길이 K인 연속 구간의 최대 합 | 슬라이딩 윈도우 (또는 누적합) |
| 합이 S 이상인 가장 짧은 연속 구간 (양수만) | 투 포인터 |
| 합이 정확히 S인 연속 구간 개수 (양수만) | 투 포인터 |
| 합이 S인 구간 개수 (음수 있음) | 누적합 + HashMap |
| 정렬된 배열에서 두 수의 합 | 양 끝 투 포인터 |
| 구간에 한꺼번에 +v를 여러 번 | 차분 배열 (끝나고 누적합 한 번) |

## 템플릿 — 누적합 (1칸 밀기: S[0] = 0)

```java
long[] S = new long[N + 1];
for (int i = 0; i < N; i++) S[i + 1] = S[i] + a[i];
// a[i..j] 합 (0번부터 센 i, j) = S[j + 1] - S[i]
// 1번부터 센 [i, j] 합         = S[j] - S[i - 1]
```

## 템플릿 — 2차원 누적합

```java
long[][] S = new long[N + 1][M + 1];
for (int i = 1; i <= N; i++)
    for (int j = 1; j <= M; j++)
        S[i][j] = a[i - 1][j - 1] + S[i - 1][j] + S[i][j - 1] - S[i - 1][j - 1];
// (r1, c1) ~ (r2, c2) 합, 1번부터:
// S[r2][c2] - S[r1 - 1][c2] - S[r2][c1 - 1] + S[r1 - 1][c1 - 1]
```

## 템플릿 — 고정 길이 윈도우

```java
long sum = 0;
for (int i = 0; i < K; i++) sum += a[i];
long best = sum;                        // 0이 아니라 첫 구간 값으로 시작
for (int i = K; i < N; i++) {
    sum += a[i] - a[i - K];             // 들어온 것 + , 나간 것 -
    best = Math.max(best, sum);
}
```

## 템플릿 — 투 포인터 (합 ≥ S인 가장 짧은 구간, 원소가 양수)

```java
int best = Integer.MAX_VALUE, lo = 0;
long sum = 0;
for (int hi = 0; hi < N; hi++) {
    sum += a[hi];                       // 오른쪽 늘리기
    while (sum >= S) {                  // 조건 만족하는 동안 왼쪽 줄이기
        best = Math.min(best, hi - lo + 1);
        sum -= a[lo++];
    }
}
// best가 그대로면 답 없음 (보통 0 출력)
```

## 템플릿 — 합이 K인 구간 개수 (음수 가능)

```java
Map<Long, Integer> seen = new HashMap<>();
seen.put(0L, 1);                        // 빈 앞부분
long pre = 0, count = 0;
for (int x : a) {
    pre += x;
    count += seen.getOrDefault(pre - K, 0);
    seen.merge(pre, 1, Integer::sum);
}
```

## 함정

- 누적합 배열은 **N + 1칸**, `S[0] = 0`. 그래야 첫 구간에 분기가 필요 없다
- 합은 long으로 (10만 개 × 10만 = 100억)
- 최댓값은 **첫 구간 값** 또는 `Long.MIN_VALUE`로 시작 (음수가 있으면 0은 틀림)
- 투 포인터는 **원소가 모두 양수**(구간을 늘리면 합이 늘어남)일 때만. 음수가 있으면 누적합 + 해시
- 원형 배열(연속 부분 수열 합의 개수)은 배열을 두 번 이어 붙이거나 `% N`

## 🔴 내가 틀린 것

- [boj 2559 수열](../stage1/day6/boj2559/): 0번부터 채운 누적 합이면 첫 구간(i == K-1)을 따로 처리해야 함 → N+1칸 + `S[0] = 0`이면 분기 없음. 온도가 음수일 수 있어 max는 MIN_VALUE로
- [boj 11659 구간 합 구하기 4](../stage1/day6/boj11659/): 재풀이 혼자 성공

## 연습 문제

- stage2/A/u13: [boj 11660 구간 합 구하기 5](https://www.acmicpc.net/problem/11660) · [pg 131701 연속 부분 수열 합의 개수](https://school.programmers.co.kr/learn/courses/30/lessons/131701) · [boj 10986 나머지 합](https://www.acmicpc.net/problem/10986) · [pg 92344 파괴되지 않은 건물](https://school.programmers.co.kr/learn/courses/30/lessons/92344) (2차원 차분)
- stage2/A/u14: [pg 178870 연속된 부분 수열의 합](https://school.programmers.co.kr/learn/courses/30/lessons/178870) · [boj 2003 수들의 합 2](https://www.acmicpc.net/problem/2003) · [boj 2470 두 용액](https://www.acmicpc.net/problem/2470) · [boj 1806 부분합](https://www.acmicpc.net/problem/1806) · [pg 67258 보석 쇼핑](https://school.programmers.co.kr/learn/courses/30/lessons/67258)

## 참고

- [USACO Guide — Prefix Sums](https://usaco.guide/silver/prefix-sums) · [Two Pointers](https://usaco.guide/silver/two-pointers)
