# 00 시간복잡도

[← 목차](README.md) · 교재 [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) 01

## 한눈에

- 코드를 짜기 전에 **N 제한 → 가능한 복잡도**부터 정한다
- 1초에 대략 **1억 번** 연산 (Java는 JVM 시작 시간 때문에 조금 여유 있게)
- 반복문이 몇 겹인지, 반복문 안에서 부르는 메서드가 O(몇)인지 같이 센다

## 기준표

| 복잡도 | N = 10만일 때 | 1초 안에 되는 N |
| --- | --- | --- |
| O(1), O(log N) | 1, 17 | 무엇이든 |
| O(N) | 10만 | 약 1억 |
| O(N log N) | 약 170만 | 약 500만 |
| O(N²) | 100억 ❌ | 약 1만 |
| O(N³) | ❌ | 약 500 |
| O(2ᴺ) | ❌ | 약 25 |
| O(N!) | ❌ | 약 10 |

외워 둘 값: 2¹⁰ ≈ 1,000 · 2²⁰ ≈ 100만 · 10! ≈ 363만 · 12! ≈ 4.8억 · log₂(10만) ≈ 17

## 숨은 비용 (Java)

| 코드 | 비용 | 그래서 |
| --- | --- | --- |
| `s.toLowerCase()`, `s.substring()`, `s + t` | O(길이) | 반복문 밖에서 한 번만 |
| `list.contains(x)`, `list.remove(0)` (ArrayList) | O(N) | `HashSet`, `ArrayDeque`로 |
| `Arrays.sort(int[])` | O(N log N) | 반복문 안에서 매번 정렬하지 않는다 |
| `pq.offer`, `pq.poll` | O(log N) | 힙 N번 = O(N log N) |
| `map.get`, `set.contains` (Hash) | 평균 O(1) | |
| `System.out.println` N번 | 느림 | `StringBuilder`에 모았다가 한 번 출력 |

## 공간

- `int` 4바이트, `long` 8바이트. `int[1억]` ≈ 400MB → 대부분 메모리 초과
- 대략 `int` 배열 **1,000만~3,000만 칸**까지 안전 (256MB 기준)
- 재귀 깊이가 1만을 넘으면 StackOverflow 위험 → 반복문/BFS로 바꾸기

## 🔴 내가 틀린 것

- [boj 1157](../stage1/day1/boj1157/): `toLowerCase()`를 반복문 안에서 호출 → O(N²)
- [boj 24262](../stage1/day1/boj24262/): 반복문이 없으면 수행 횟수 1, 차수 0
- [boj 24265](../stage2/A/u01/boj24265/): 이중 for문을 그대로 돌림 → 1,250억 번. 횟수는 n(n-1)/2로 계산, long 필요
- [boj 1927](../stage1/day3/boj1927/) · [pg 42626](../stage1/day3/pg42626/): 힙을 N번 쓰면 O(N)이 아니라 **O(N log N)**

## 연습 문제

- boj 24262~24267 알고리즘 수업 - 수행 시간 시리즈 ([24265](https://www.acmicpc.net/problem/24265)는 stage2/A/u01)

## 참고

- [USACO Guide — Time Complexity](https://usaco.guide/bronze/time-comp)
- [Big-O Cheat Sheet](https://www.bigocheatsheet.com/)
