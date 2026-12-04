// 문제 페이지의 입출력 예를 옮겨 적는다. 제출하지 않는 파일.
public class Test {
    public static void main(String[] args) {
        Solution s = new Solution();

        Check.eq(s.solution(80, new int[][]{{80, 20}, {50, 40}, {30, 10}}), 3);
        // 반례: 첫 던전은 못 들어가도 다음 던전은 들어갈 수 있음
        Check.eq(s.solution(40, new int[][]{{80, 20}, {30, 10}}), 1);
        // 반례: 아무 던전도 못 들어감
        Check.eq(s.solution(1, new int[][]{{2, 1}}), 0);
        // 반례: 최대 개수 8개 모두 돌 수 있음
        Check.eq(s.solution(5000, new int[][]{{1, 1}, {1, 1}, {1, 1}, {1, 1}, {1, 1}, {1, 1}, {1, 1}, {1, 1}}), 8);

        Check.done();
    }
}
