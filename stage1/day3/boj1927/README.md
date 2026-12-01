# 최소 힙

- 링크: https://www.acmicpc.net/problem/1927
- 교재: stage1/day3 · 필수
- 상태: 혼자 성공
- 풀이 시간: 10분
- 제한: 1초 (Java 2초), 128MB, N ≤ 100,000, x < 2^31

## 풀이 메모

- 처음 접근: x가 0이면 최솟값 꺼내서 출력, 아니면 PriorityQueue에 넣기
- 핵심 아이디어: 기본 PriorityQueue가 최소 힙. 비어 있을 때 0 출력 처리 (처음엔 0을 넣었다 빼는 식으로 꼬아서 짬)
- 시간·공간복잡도: 시간 O(N log N) (offer·poll이 O(log N)), 공간 O(N). 처음엔 시간을 O(N)으로 착각
- 막힌 곳: 없음
