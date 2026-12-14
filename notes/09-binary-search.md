# 09 이분 탐색 · 매개변수 탐색

[← 목차](README.md) · 교재 [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) 12 · [3단계](https://app.notion.com/p/4236a9dfffa481a08827f029a4471207) 05 · 연습 `./drill lower-bound` · `first-true` · `last-true`

## 한눈에

- **정렬된** 범위를 반씩 줄인다 → O(log N). 10억도 30번
- 모든 이분 탐색은 "**false … false true … true**에서 첫 true 찾기"로 통일할 수 있다
- 구간은 **반열린 `[lo, hi)`**, 반복은 `while (lo < hi)`, 끝나면 `lo == hi`가 답

## 언제 쓰나

- 정렬된 배열에서 x가 있나 / 몇 개인가 / x 이상 첫 위치
- **매개변수 탐색**: "조건을 만족하는 최솟값/최댓값" + 답의 범위가 크다 (랜선, 나무, 입국심사, 공유기)
  → 답을 정해 놓고 "이 값이면 되나?"(O(N))를 이분 탐색 → O(N log 범위)

## 템플릿 — lower / upper bound

```java
// x 이상이 처음 나오는 위치. 없으면 a.length
static int lowerBound(int[] a, int x) {
    int lo = 0, hi = a.length;
    while (lo < hi) {
        int mid = lo + (hi - lo) / 2;
        if (a[mid] >= x) hi = mid;
        else lo = mid + 1;
    }
    return lo;
}
// x 초과가 처음 나오는 위치: 조건만 a[mid] > x
// x의 개수 = upperBound(a, x) - lowerBound(a, x)
// x가 있나? = (lo < a.length && a[lo] == x)   ← lo < length 먼저
```

내장: `Arrays.binarySearch(a, x)`는 있으면 위치(중복이면 아무 위치), 없으면 음수. 개수·첫 위치가 필요하면 직접 짠다.

## 템플릿 — 매개변수 탐색

```java
// 최솟값: ok가 처음 true인 값 (ok는 false…true 모양, ok(hi)는 true)
static long firstTrue(long lo, long hi) {
    while (lo < hi) {
        long mid = lo + (hi - lo) / 2;
        if (ok(mid)) hi = mid;
        else lo = mid + 1;
    }
    return lo;
}

// 최댓값: ok가 마지막으로 true인 값 (ok는 true…false 모양, ok(lo)는 true)
static long lastTrue(long lo, long hi) {
    while (lo < hi) {
        long mid = lo + (hi - lo + 1) / 2;   // 올림! 안 하면 lo = mid에서 무한 반복
        if (ok(mid)) lo = mid;
        else hi = mid - 1;
    }
    return lo;
}

// 예) 나무 자르기: 높이 h로 잘랐을 때 얻는 나무 ≥ M 인 최대 h → lastTrue(0, 최대 높이)
static boolean ok(long h) {
    long sum = 0;
    for (int t : trees) if (t > h) sum += t - h;
    return sum >= M;
}
```

| 문제 | 찾는 것 | 모양 |
| --- | --- | --- |
| 랜선 자르기 | 만들 수 있는 최대 길이 | lastTrue (lo = 1, 0으로 나누기 주의) |
| 나무 자르기 | 최대 절단 높이 | lastTrue |
| 공유기 설치 | 최대 최소 간격 | lastTrue |
| 입국심사 | 모두 심사받는 최소 시간 | firstTrue (hi = 가장 느린 심사관 × n, long) |

## 함정

- `mid = (lo + hi) / 2`는 넘칠 수 있다 → `lo + (hi - lo) / 2`, 범위가 크면 `long`
- 최댓값 찾기에서 mid를 **올림**하지 않으면 무한 반복
- `ok()` 안의 합계가 int를 넘는다 (나무 자르기, 입국심사) → long
- 답의 범위 lo·hi를 문제 조건에서 정확히. hi가 정말 답이 될 수 있는 값인지 확인
- 정렬 안 한 배열에 쓰면 틀린다

## 🔴 내가 틀린 것

- [boj 1920 수 찾기](../stage1/day5/boj1920/): upper(`>`)로 하면 x를 지나쳐서 안 됨 → lower(`>=`)로 x 위에 멈춤. `A[lo]` 보기 전에 `lo < N` 먼저

## 연습 문제

- 1단계: [boj 10816 숫자 카드 2](https://www.acmicpc.net/problem/10816) (upper − lower)
- stage2/A/u12: [boj 1654 랜선 자르기](https://www.acmicpc.net/problem/1654) · [boj 2805 나무 자르기](https://www.acmicpc.net/problem/2805) · [boj 2110 공유기 설치](https://www.acmicpc.net/problem/2110) · [pg 43238 입국심사](https://school.programmers.co.kr/learn/courses/30/lessons/43238) · [pg 43236 징검다리](https://school.programmers.co.kr/learn/courses/30/lessons/43236)
- stage3/u05: [boj 6236 용돈 관리](https://www.acmicpc.net/problem/6236) · [boj 1300 K번째 수](https://www.acmicpc.net/problem/1300)

## 참고

- [cp-algorithms — Binary search](https://cp-algorithms.com/num_methods/binary_search.html) (lower bound와 "답에 대한 이분 탐색")
- [USACO Guide — Binary Search](https://usaco.guide/silver/binary-search)
- [Arrays.binarySearch](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Arrays.html)
