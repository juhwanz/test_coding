// 문제 페이지의 입출력 예를 옮겨 적는다. 제출하지 않는 파일.
// 예: Check.eq(new Solution().solution(new int[]{1, 2, 3}, 2), 5);
// 반환형이 long이면 기대값에 L을 붙인다 (5L). 배열은 new int[]{...}로 적는다.
public class Test {
    public static void main(String[] args) {
        Solution s = new Solution();

        Check.eq(s.solution(new int[]{1, 2, 3, 9, 10, 12}, 7), 2);

        Check.eq(s.solution(new int[]{10, 10}, 7), 0);
        Check.eq(s.solution(new int[]{0, 0}, 0), 0);
        Check.eq(s.solution(new int[]{0, 0}, 1), -1);
        Check.eq(s.solution(new int[]{1, 2}, 3), 1);
        Check.eq(s.solution(new int[1000000], 1), -1);
        int[] big = new int[128];
        java.util.Arrays.fill(big, 1000000);
        Check.eq(s.solution(big, 1000000000), 127);
        Check.eq(s.solution(new int[]{7, 8}, 7), 0);

        Check.done();
    }
}
