# 16 구현 · 시뮬레이션

[← 목차](README.md) · 교재 [3단계](https://app.notion.com/p/4236a9dfffa481a08827f029a4471207) 01 · 연습 `./drill rotate`

## 한눈에

- 알고리즘보다 **문제에 적힌 규칙을 실수 없이 옮기는 것**이 핵심
- 코드 전에 규칙을 **주석으로 번호 매겨** 나누고, 한 규칙 = 한 메서드
- 대부분 격자 + 방향 배열. 범위 검사와 종료 조건에서 틀린다

## 방향 배열

```java
// 상 우 하 좌 (시계 방향 순서) → 오른쪽으로 돌기 d = (d + 1) % 4, 왼쪽 d = (d + 3) % 4
int[] dr = {-1, 0, 1, 0};
int[] dc = {0, 1, 0, -1};
// 반대 방향: (d + 2) % 4

// 8방향
int[] dr8 = {-1, -1, -1, 0, 0, 1, 1, 1};
int[] dc8 = {-1, 0, 1, -1, 1, -1, 0, 1};
```

문제의 방향 번호(예: 0 북 1 동 2 남 3 서)를 **문제에 적힌 순서 그대로** 배열에 넣는다.

## 템플릿 — 2차원 배열 회전

```java
// 시계 방향 90도: R×C → C×R
static int[][] rotate(int[][] a) {
    int R = a.length, C = a[0].length;
    int[][] b = new int[C][R];
    for (int r = 0; r < R; r++)
        for (int c = 0; c < C; c++)
            b[c][R - 1 - r] = a[r][c];
    return b;
}
// 반시계 90도: b[C - 1 - c][r] = a[r][c]
// 180도: b[R - 1 - r][C - 1 - c] = a[r][c]
```

## 기타 도구

```java
int[][] copy = new int[R][];
for (int i = 0; i < R; i++) copy[i] = a[i].clone();   // 2차원은 줄마다 clone (a.clone()은 얕은 복사)

boolean in(int r, int c) { return 0 <= r && r < R && 0 <= c && c < C; }

// 시간 문자열 "HH:MM" → 분
String[] t = s.split(":");
int minutes = Integer.parseInt(t[0]) * 60 + Integer.parseInt(t[1]);

// 원형으로 한 칸 밀기 (컨베이어 벨트)
int last = belt[n - 1];
for (int i = n - 1; i > 0; i--) belt[i] = belt[i - 1];
belt[0] = last;
```

## 실수 방지 순서

1. 규칙을 번호 매긴 주석으로 적는다 (같은 시간에 동시에 일어나는 일인지 순서대로인지 표시)
2. "동시에" 퍼지는 것(미세먼지 확산)은 **새 배열에 계산하고 마지막에 바꾼다**
3. 예제를 단계별로 출력해 보며 맞춘다 (제출 전에 출력 지우기)
4. 끝나는 조건: 언제 멈추는지, 몇 단계째를 출력하는지 (0단계부터? 1단계부터?)

## 함정

- 2차원 배열 `clone()`은 바깥만 복사된다
- `r`(행)·`c`(열)와 `x`·`y`가 섞이는 문제 (문제의 x가 가로인지 세로인지)
- 같은 단계에서 바뀐 값을 바로 다음 칸 계산에 써 버리는 실수 → 임시 배열

## 🔴 내가 틀린 것

- [pg 42626 더 맵게](../stage1/day3/pg42626/): 종료 조건을 `< K` / `> K`로 나눠 `== K`가 빠짐 → 무한 반복

## 연습 문제

- stage3/u01: [boj 14499 주사위 굴리기](https://www.acmicpc.net/problem/14499) · [boj 14503 로봇 청소기](https://www.acmicpc.net/problem/14503) · [boj 20055 컨베이어 벨트 위의 로봇](https://www.acmicpc.net/problem/20055) · [boj 17144 미세먼지 안녕!](https://www.acmicpc.net/problem/17144) · [boj 15685 드래곤 커브](https://www.acmicpc.net/problem/15685) · [pg 92341 주차 요금 계산](https://school.programmers.co.kr/learn/courses/30/lessons/92341) · [pg 60057 문자열 압축](https://school.programmers.co.kr/learn/courses/30/lessons/60057)
- stage3/u07: [pg 49994 방문 길이](https://school.programmers.co.kr/learn/courses/30/lessons/49994)

## 참고

- [USACO Guide — Simulation](https://usaco.guide/bronze/simulation) · [Rectangle Geometry](https://usaco.guide/bronze/rect-geo)
