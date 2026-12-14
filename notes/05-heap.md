# 05 힙 (PriorityQueue)

[← 목차](README.md) · 교재 [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) 07 · 연습 `./drill k-smallest`

## 한눈에

- 넣고 빼도 항상 **가장 작은(또는 큰) 것**을 O(log N)에 꺼낸다
- Java `PriorityQueue`는 기본이 **최소 힙**
- 값이 계속 들어오고 나가면서 최솟값이 필요할 때. 한 번만 필요하면 정렬로 충분

## 언제 쓰나

- "가장 작은 두 개를 꺼내 섞어서 다시 넣는다" · 작업 스케줄링 · K번째로 큰 수
- 다익스트라의 "아직 확정 안 된 것 중 가장 가까운 정점"

## 템플릿

```java
PriorityQueue<Integer> min = new PriorityQueue<>();                          // 최소 힙
PriorityQueue<Integer> max = new PriorityQueue<>(Collections.reverseOrder()); // 최대 힙

min.offer(x);        // 넣기 O(log N)
min.peek();          // 최솟값 보기 O(1), 비면 null
min.poll();          // 최솟값 꺼내기 O(log N), 비면 null

// 배열을 기준으로: [시간, 번호] 시간 오름차순, 같으면 번호 오름차순
PriorityQueue<int[]> pq = new PriorityQueue<>(
        (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(a[1], b[1]));

// 절댓값 힙 (boj 11286): 절댓값 작은 순, 같으면 실제 값 작은 순
PriorityQueue<Integer> abs = new PriorityQueue<>(
        (a, b) -> Math.abs(a) != Math.abs(b) ? Integer.compare(Math.abs(a), Math.abs(b))
                                             : Integer.compare(a, b));

// 큰 값 K개만 유지: 크기 K인 최소 힙
PriorityQueue<Integer> topK = new PriorityQueue<>();
for (int x : arr) {
    topK.offer(x);
    if (topK.size() > K) topK.poll();   // 가장 작은 것을 버린다
}
// topK.peek() == K번째로 큰 수
```

### 섞기 반복 (더 맵게 모양)

```java
PriorityQueue<Long> pq = new PriorityQueue<>();
for (int s : scoville) pq.offer((long) s);
int cnt = 0;
while (pq.peek() < K) {                  // 가장 작은 값이 K 이상이면 끝 (== K 포함)
    if (pq.size() < 2) return -1;        // 섞을 수 없는데 아직 K 미만
    long a = pq.poll(), b = pq.poll();
    pq.offer(a + b * 2);                 // long: int를 넘을 수 있다
    cnt++;
}
return cnt;
```

## 함정

- `for (int x : pq)`로 순회하면 **정렬된 순서가 아니다**. 순서대로 보려면 `poll()`을 반복
- 중간 원소 삭제 `pq.remove(x)`는 O(N). 많이 필요하면 `TreeMap<값, 개수>`로 (이중우선순위큐)
- 비교자에서 `a - b` 대신 `Integer.compare`

## 🔴 내가 틀린 것

- [pg 42626 더 맵게](../stage1/day3/pg42626/): `< K` / `> K`로 나눠서 `== K`일 때 무한 반복. -1은 남은 개수 확인 후에. 섞은 값 int 넘침 (재풀이 혼자 성공)
- [boj 1927 최소 힙](../stage1/day3/boj1927/): 혼자 성공. 시간복잡도를 O(N)으로 착각 → O(N log N)

## 연습 문제

- stage2/A/u07: [boj 11286 절댓값 힙](https://www.acmicpc.net/problem/11286) · [boj 11279 최대 힙](https://www.acmicpc.net/problem/11279) · [pg 42627 디스크 컨트롤러](https://school.programmers.co.kr/learn/courses/30/lessons/42627) · [pg 42628 이중우선순위큐](https://school.programmers.co.kr/learn/courses/30/lessons/42628)

## 참고

- [PriorityQueue](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/PriorityQueue.html) (공식 문서: iterator 순서는 보장하지 않음, `remove(Object)`는 선형 시간)
