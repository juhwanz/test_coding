// 문제 페이지의 입출력 예를 옮겨 적는다. 제출하지 않는 파일.
// 예: Check.eq(new Solution().solution(new int[]{1, 2, 3}, 2), 5);
// 반환형이 long이면 기대값에 L을 붙인다 (5L). 배열은 new int[]{...}로 적는다.
public class Test {
    public static void main(String[] args) {
        Solution s = new Solution();

        Check.eq(s.solution(new int[][]{{60, 50}, {30, 70}, {60, 30}, {80, 40}}), 4000);
        Check.eq(s.solution(new int[][]{{10, 7}, {12, 3}, {8, 15}, {14, 7}, {5, 15}}), 120);
        Check.eq(s.solution(new int[][]{{14, 4}, {19, 6}, {6, 16}, {18, 7}, {7, 11}}), 133);
        Check.eq(s.solution(new int[][]{{3, 5}}), 15); // 반례: 명함 1장
        Check.eq(s.solution(new int[][]{{1000, 1000}, {1000, 1000}}), 1000000); // 반례: 최대값

        Check.done();
    }
}
