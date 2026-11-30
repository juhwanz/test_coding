// 문제 페이지의 입출력 예를 옮겨 적는다. 제출하지 않는 파일.
// 예: Check.eq(new Solution().solution(new int[]{1, 2, 3}, 2), 5);
// 반환형이 long이면 기대값에 L을 붙인다 (5L). 배열은 new int[]{...}로 적는다.
public class Test {
    public static void main(String[] args) {
        Solution s = new Solution();

        Check.eq(s.solution(new int[]{1, 5, 2, 6, 3, 7, 4}, new int[][]{{2, 5, 3}, {4, 4, 1}, {1, 7, 3}}), new int[]{5, 6, 3});

        // 반례: array 길이 1, i == j
        Check.eq(s.solution(new int[]{7}, new int[][]{{1, 1, 1}}), new int[]{7});
        // 반례: 모두 같은 값
        Check.eq(s.solution(new int[]{3, 3, 3, 3}, new int[][]{{1, 4, 2}, {2, 3, 2}}), new int[]{3, 3});
        // 반례: 마지막 원소까지 자르고 k = 구간 길이 (가장 큰 값)
        Check.eq(s.solution(new int[]{9, 1, 8, 2}, new int[][]{{1, 4, 4}, {3, 4, 1}}), new int[]{9, 2});
        // 반례: 정렬 후 원본 array가 안 바뀌어야 다음 command가 맞음
        Check.eq(s.solution(new int[]{5, 4, 3, 2, 1}, new int[][]{{1, 5, 1}, {1, 1, 1}}), new int[]{1, 5});

        Check.done();
    }
}
