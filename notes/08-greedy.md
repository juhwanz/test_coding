# 08 그리디

[← 목차](README.md) · 교재 [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) 11 · 연습 `./drill meetings`

## 한눈에

- 매 순간 **지금 가장 좋아 보이는 것**을 고르고 뒤돌아보지 않는다
- 대부분 **정렬 + 한 번 훑기** = O(N log N)
- 맞는지 확신이 없으면 작은 예로 반례를 찾아본다. 반례가 나오면 DP·완탐으로

## 언제 쓰나

- "최대한 많이 / 최소 개수로" + 고르는 기준이 하나로 정해질 것 같을 때
- 큰 단위가 작은 단위의 배수인 동전 (boj 11047). 배수가 아니면 DP

## 대표 기준

| 문제 | 정렬 기준 | 고르는 법 |
| --- | --- | --- |
| 회의실 배정 | **끝나는 시간** 오름차순 (같으면 시작 시간) | 이전 끝 ≤ 시작이면 선택 |
| ATM (boj 11399) | 걸리는 시간 오름차순 | 누적 합의 합 |
| 동전 0 | 큰 동전부터 | `cnt += K / coin; K %= coin` |
| 구명보트 | 몸무게 정렬 + 투 포인터 | 가장 무거운 사람 + 가장 가벼운 사람 |
| 큰 수 만들기 | (스택) | 앞자리가 뒷자리보다 작으면 뺀다 |
| 체육복 | 번호순 | 앞 사람부터 빌려주기 |

## 템플릿 — 회의실 배정

```java
Arrays.sort(m, (a, b) -> a[1] != b[1] ? Integer.compare(a[1], b[1])
                                      : Integer.compare(a[0], b[0]));
int cnt = 0, end = Integer.MIN_VALUE;
for (int[] x : m) {
    if (x[0] >= end) {          // 끝나는 시간 = 다음 시작 가능
        cnt++;
        end = x[1];
    }
}
```

## 정당성 확인 (교환 논증)

"최적해에서 내 선택과 다른 것을 내 선택으로 바꿔도 손해가 없다"를 한 줄로 말할 수 있으면 그리디가 맞다.
회의실: 가장 빨리 끝나는 회의로 바꾸면 남은 시간이 줄지 않는다.

## 함정

- 정렬 기준을 시작 시간으로 잡으면 틀린다 (긴 회의 하나가 다 막음)
- 시작 = 끝인 회의(길이 0)가 있으면 **같으면 시작 시간 순** 보조 기준이 필요
- 합이 커질 수 있으면 long

## 연습 문제

- 1단계: [boj 11399 ATM](../stage1/day5/boj11399/) (미풀이) · [pg 42862 체육복](https://school.programmers.co.kr/learn/courses/30/lessons/42862)
- stage2/A/u11: [boj 1931 회의실 배정](https://www.acmicpc.net/problem/1931) · [pg 42885 구명보트](https://school.programmers.co.kr/learn/courses/30/lessons/42885) · [boj 11047 동전 0](https://www.acmicpc.net/problem/11047) · [pg 42883 큰 수 만들기](https://school.programmers.co.kr/learn/courses/30/lessons/42883)

## 참고

- [USACO Guide — Greedy with Sorting](https://usaco.guide/silver/greedy-sorting)
