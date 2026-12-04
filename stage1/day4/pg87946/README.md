# 피로도

- 링크: https://school.programmers.co.kr/learn/courses/30/lessons/87946
- 교재: stage1/day4 · 대체
- 상태: 풀이 참고
- 풀이 시간: (예: 25분, 힌트 받은 시점 18분)
- 제한: 던전 개수 1 ≤ N ≤ 8, 1 ≤ k ≤ 5,000

## 풀이 메모

- 처음 접근: 순열로 던전 순서를 정함. 그런데 for문 안에서 i 대신 depth를 써서 순서가 하나뿐이었음
- 핵심 아이디어: perm 한 번 = 아직 안 간 던전 i 하나 고르기. 못 들어가면 continue로 건너뛰고, max는 매 호출마다 depth로 갱신
- 시간·공간복잡도: O(N!·N), N ≤ 8이라 약 32만 번 → 충분 / 공간 O(N)
- 막힌 곳: depth와 i 구분. 못 들어가는 던전에서 바로 return해서 다른 던전을 안 봄. static max 초기화 안 함
