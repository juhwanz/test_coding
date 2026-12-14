# 06 완전탐색 · 백트래킹

[← 목차](README.md) · 교재 [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) 08·10 · [3단계](https://app.notion.com/p/4236a9dfffa481a08827f029a4471207) 03 · 연습 `./drill subsets` · `permutation` · `combination`

더 자세한 표: [완전탐색 정리 (day4)](../stage1/day4/완탐정리.md) · 내 템플릿 원본: [Templates.java](../stage1/완전탐색/Templates.java)

## 한눈에

- **후보 개수 × 후보 하나 확인 비용 ≤ 약 1억**이면 다 해 본다
- 고르는 방식 3가지: **조합**(순서 X) · **순열**(순서 O) · **부분집합**(몇 개든)
- 백트래킹 = 순열/조합 재귀 + **안 될 가지는 미리 잘라내기**

## 고르기 구분

| 질문 | 예 → | 아니오 → |
| --- | --- | --- |
| 뽑는 개수가 정해져 있나? | 조합·순열 | 부분집합 (2ᴺ) |
| 순서가 바뀌면 다른 답인가? | 순열 nPr (N ≤ 10) | 조합 nCr |
| 같은 걸 또 뽑아도 되나? | 중복 순열 nʳ · 중복 조합 | 그대로 |

## 템플릿

```java
static int n, r;
static int[] arr, picked;      // picked: 고른 값 (길이 r)
static boolean[] visited;      // 순열에서 이미 쓴 번호

// 조합 nCr: 지금보다 뒤 번호만
static void comb(int start, int depth) {
    if (depth == r) { /* picked 사용 */ return; }   // 조건과 상관없이 return
    for (int i = start; i < n; i++) {
        picked[depth] = arr[i];
        comb(i + 1, depth + 1);                     // 중복 조합이면 comb(i, depth + 1)
    }
}

// 순열 nPr: 안 쓴 것 하나 골라 다음 자리, 돌아오면 되돌리기
static void perm(int depth) {
    if (depth == r) { /* picked 사용 */ return; }
    for (int i = 0; i < n; i++) {
        if (visited[i]) continue;                   // 중복 순열이면 visited 확인을 뺀다
        visited[i] = true;
        picked[depth] = arr[i];                     // for문 안은 전부 i 기준
        perm(depth + 1);
        visited[i] = false;
    }
}

// 부분집합 2ⁿ: 넣는다 / 안 넣는다
static void subset(int idx, int sum) {
    if (idx == n) { /* sum 사용 (공집합 포함) */ return; }
    subset(idx + 1, sum + arr[idx]);
    subset(idx + 1, sum);
}

// 부분집합 비트마스크 버전 (N ≤ 20)
for (int mask = 0; mask < (1 << n); mask++) {
    for (int i = 0; i < n; i++) if ((mask & (1 << i)) != 0) { /* i 포함 */ }
}
```

- r이 2·3이면 재귀 대신 `for i { for j = i+1 { for k = j+1 } }`가 더 간단
- N과 M 출력은 `StringBuilder`에 모아서 (출력이 수십만 줄)

### 가지치기 (백트래킹)

```java
static void dfs(int depth, int sum) {
    if (sum > M) return;                // 이미 넘었으면 더 볼 필요 없음
    if (depth == r) { ... return; }
    ...
}
```

N-Queen: 열·대각선 사용 여부를 `boolean[]`로 들고 다니며 놓을 수 없는 칸을 건너뛴다 (`col[c]`, `d1[r + c]`, `d2[r - c + n - 1]`).

## 함정

- **종료 조건의 `return`은 if 안 조건과 상관없이** 둔다. 안 그러면 r개를 넘어 계속 뽑는다
- 순열 for문 안에서 `depth`와 `i`를 헷갈리지 않기: 고르는 건 `i`, 자리는 `depth`
- 못 고르는 후보는 `return`이 아니라 `continue` (다른 후보까지 버리게 됨)
- 배열(`picked`, `visited`)은 **호출 전에** `new`로 만든다
- 프로그래머스: static 결과 변수는 `solution` 시작에서 초기화

## 🔴 내가 틀린 것

- [boj 2798 블랙잭](../stage1/day4/boj2798/): `depth == 3`이면 무조건 return. `sum <= M` (같은 값 포함). 답 갱신할 때 min도 같이
- [pg 87946 피로도](../stage1/day4/pg87946/): for문 안을 depth 기준으로 씀 → i 기준. 못 들어가면 continue. static max 초기화
- [pg 12977 소수 만들기](../stage1/day1/pg12977/): 3중 for (j = i+1, k = j+1) + √x 소수 판별 (재풀이 혼자 성공)
- [pg 86491 최소직사각형](../stage1/day4/pg86491/): 2ⁿ 완탐이 필요 없었다. 명함마다 긴 변을 한쪽으로 → 완탐 전에 **규칙이 있나** 먼저 보기

## 연습 문제

- 1단계: [boj 15649 N과 M (1)](../stage1/day4/boj15649/) (미풀이)
- stage2/A/u08: [pg 42842 카펫](https://school.programmers.co.kr/learn/courses/30/lessons/42842) · [boj 2231 분해합](https://www.acmicpc.net/problem/2231) · [boj 2309 일곱 난쟁이](https://www.acmicpc.net/problem/2309) · [pg 42840 모의고사](https://school.programmers.co.kr/learn/courses/30/lessons/42840)
- stage2/A/u10: [boj 15650 N과 M (2)](https://www.acmicpc.net/problem/15650) · [pg 42839 소수 찾기](https://school.programmers.co.kr/learn/courses/30/lessons/42839) · [boj 9663 N-Queen](https://www.acmicpc.net/problem/9663)
- stage3/u03: [boj 14888 연산자 끼워넣기](https://www.acmicpc.net/problem/14888) · [boj 15686 치킨 배달](https://www.acmicpc.net/problem/15686) · [pg 92342 양궁대회](https://school.programmers.co.kr/learn/courses/30/lessons/92342)

## 참고

- [USACO Guide — Complete Search](https://usaco.guide/bronze/intro-complete) · [Complete Search with Recursion](https://usaco.guide/bronze/complete-rec)
- [cp-algorithms — Generating combinations](https://cp-algorithms.com/combinatorics/generating_combinations.html)
