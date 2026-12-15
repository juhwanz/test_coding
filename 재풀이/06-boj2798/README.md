# 블랙잭

- 원래 폴더: stage1/day4/boj2798
- 링크: https://www.acmicpc.net/problem/2798
- 상태: 혼자 성공
- 풀이 시간: 5분
- 제한: 1초, 128MB, 3 ≤ N ≤ 100, 10 ≤ M ≤ 300,000, 카드 ≤ 100,000

## 풀이 메모

- 처음 접근: 재귀 조합 comb(start, depth, sum)으로 3장을 골라 합을 확인
- 핵심 아이디어: depth == 3이면 return. sum <= M인 것만 보고, M과의 차이가 min보다 작으면 min과 답을 같이 갱신
- 시간·공간복잡도: 시간 O(N³) (C(100,3) 약 16만 번), 공간 O(N)
- 막힌 곳: 첫 호출을 depth 3으로 시작함, Math.abs만 비교해서 M을 넘는 합도 답이 됨 (sum <= M 조건 빠짐)
