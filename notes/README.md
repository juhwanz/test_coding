# 개념 정리 (요약 참고서)

유형마다 **한눈에 · 언제 쓰나 · 템플릿 · 함정 · 내 문제 · 참고** 순서로 짧게 정리했다.
템플릿은 Java 17로 컴파일·실행해서 확인한 코드다. 🔴 표시는 내가 실제로 틀렸던 곳 ([오답노트](../오답노트.md)에서 옮김).

[← 저장소 처음으로](../README.md)

## 목차

| # | 유형 | 문제에서 보이는 신호 | 교재 |
| --- | --- | --- | --- |
| 00 | [시간복잡도](00-complexity.md) | 모든 문제. N 제한부터 본다 | 1단계 01 |
| 01 | [Java 기본기](01-java-basics.md) | 입출력이 많다, 문자·숫자 변환, 큰 수 | 1단계 02·03 |
| 02 | [정렬](02-sort.md) | "순서대로", "~순, 같으면 ~순", K번째 | 1단계 04 |
| 03 | [해시](03-hash.md) | "있나?", "몇 번 나왔나?", 이름·문자열로 찾기 | 1단계 05 |
| 04 | [스택 · 큐 · 덱](04-stack-queue.md) | 괄호 짝, 가장 최근 것, 먼저 온 순서 | 1단계 06 |
| 05 | [힙 (우선순위 큐)](05-heap.md) | 계속 "가장 작은/큰 것"을 꺼낸다 | 1단계 07 |
| 06 | [완전탐색 · 백트래킹](06-brute-force.md) | N이 작다 (≤ 10~20), 고르기·순서 정하기 | 1단계 08·10 · 3단계 03 |
| 07 | [DFS · BFS](07-dfs-bfs.md) | 연결, 영역 개수, 최소 이동 횟수, 격자 | 1단계 09 · 3단계 02 |
| 08 | [그리디](08-greedy.md) | "최대한 많이/적게", 정렬하면 답이 보인다 | 1단계 11 |
| 09 | [이분 탐색 · 매개변수 탐색](09-binary-search.md) | 정렬된 배열에서 찾기, "최소의 최대", 답 범위가 10억 | 1단계 12 · 3단계 05 |
| 10 | [누적합 · 슬라이딩 윈도우 · 투 포인터](10-prefix-window.md) | 구간 합을 여러 번, 연속 부분 수열 | 1단계 13·14 |
| 11 | [DP](11-dp.md) | 경우의 수, 최소/최대 + 작은 문제로 쪼개짐 | 1단계 15 · 3단계 04 |
| 12 | [수학](12-math.md) | 소수, 약수, 최대공약수, 나머지 | 2단계 15-A |
| 13 | [최단 경로](13-shortest-path.md) | 가중치 있는 간선 + 최소 비용 | 2단계 16 · 3단계 06·08 |
| 14 | [유니온 파인드 · 위상 정렬](14-union-find-topo.md) | 같은 집합인가, 최소 연결 비용, 순서 지키기 | 2단계 17·18 |
| 15 | [트리 · 펜윅 트리](15-tree.md) | 부모-자식, 순회, 값이 바뀌는 구간 합 | 2단계 15-B · 3단계 08 |
| 16 | [구현 · 시뮬레이션](16-implementation.md) | 규칙이 길게 적혀 있다, 회전, 방향 | 3단계 01 |
| 17 | [SQL](17-sql.md) | 프로그래머스 SQL | 1단계 SQL · 2단계 19 · 3단계 09 |

함께 보기: [완전탐색 정리 (day4)](../stage1/day4/완탐정리.md) · [백트래킹 템플릿 모음](../stage1/완전탐색/Templates.java) · [직접 구현 연습 목록](../drills-src/list.txt)

## N 제한을 보고 고르기

1초에 대략 **1억 번**. 자세히는 [00 시간복잡도](00-complexity.md).

| N 최대 | 가능한 복잡도 | 떠올릴 것 |
| --- | --- | --- |
| 10 | O(N!) | 순열 |
| 20 ~ 25 | O(2ᴺ) | 부분집합, 비트마스크 |
| 100 ~ 500 | O(N³) | 3중 for, 플로이드 |
| 1,000 ~ 5,000 | O(N²) | 2중 for, 2차원 DP |
| 10만 ~ 100만 | O(N log N) | 정렬, 힙, 이분 탐색, 다익스트라 |
| 1,000만 이상 | O(N) | 누적합, 투 포인터, 해시 한 번 훑기 |
| 10억 이상 (답의 범위) | O(log N) | 매개변수 탐색, 수학 공식 |

## 문제 문장 → 유형

| 문장 | 유형 |
| --- | --- |
| "최소 몇 번 만에", "최단 거리" + 간선 비용이 모두 같음 | [BFS](07-dfs-bfs.md) |
| "최소 비용" + 간선마다 비용이 다름 | [다익스트라](13-shortest-path.md) |
| "연결된 덩어리 개수", "영역", "단지" | [DFS/BFS 연결 요소](07-dfs-bfs.md) · [유니온 파인드](14-union-find-topo.md) |
| "모든 경우", "순서를 정해서", N ≤ 10 | [순열·조합 백트래킹](06-brute-force.md) |
| "구간 [i, j]의 합"을 여러 번 | [누적합](10-prefix-window.md) |
| "연속된 K개", "연속 부분 수열 합이 S 이상" | [윈도우 · 투 포인터](10-prefix-window.md) |
| "~할 수 있는 최솟값/최댓값", 답이 매우 큼 | [매개변수 탐색](09-binary-search.md) |
| "경우의 수를 10007로 나눈 나머지" | [DP](11-dp.md) |
| "가장 작은 것 두 개를 꺼내 섞는다" | [힙](05-heap.md) |
| "먼저 해야 하는 일이 있다" | [위상 정렬](14-union-find-topo.md) |
| "중복 제거", "몇 번 나왔나" | [해시](03-hash.md) |

## 외부 참고 (전체)

- [Java 17 API 문서 (Oracle)](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/module-summary.html): 메서드 이름과 반환값을 확인할 때
- [Java Collections 튜토리얼 (Oracle)](https://docs.oracle.com/javase/tutorial/collections/index.html)
- [cp-algorithms](https://cp-algorithms.com/): 알고리즘별 정확한 설명과 증명
- [USACO Guide](https://usaco.guide/): 난이도 단계별 개념과 연습 문제 (Java 코드 있음)
- [Big-O Cheat Sheet](https://www.bigocheatsheet.com/): 자료구조 연산 복잡도 표
- [백준 단계별로 풀어보기](https://www.acmicpc.net/step) · [프로그래머스 고득점 Kit](https://school.programmers.co.kr/learn/challenges?tab=algorithm_practice_kit)
- 노션 교재: [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) · [2단계](https://app.notion.com/p/4236a9dfffa481ea8bfceed193b935e5) · [3단계](https://app.notion.com/p/4236a9dfffa481a08827f029a4471207)
