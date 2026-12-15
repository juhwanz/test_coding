# 빠른 A+B

- 링크: https://www.acmicpc.net/problem/15552
- 교재: stage2/A/u02 · 대표
- 상태: 혼자 성공
- 풀이 시간: 30초
- 제한: 1초 (Java 8은 1.5초), 512MB, T ≤ 1,000,000, 1 ≤ A, B ≤ 1,000

## 풀이 메모

- 처음 접근: BufferedReader로 T줄 읽고 StringTokenizer로 A, B 나눔
- 핵심 아이디어: 입력은 BufferedReader, 출력은 StringBuilder에 모아 마지막에 한 번만
- 시간·공간복잡도: 시간 O(T), 공간 O(T) (출력 모음)
- 막힌 곳: 없음
