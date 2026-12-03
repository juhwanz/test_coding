// 문제 페이지의 입출력 예를 옮겨 적는다. 제출하지 않는 파일.
public class Test {
    public static void main(String[] args) {
        Solution s = new Solution();

        Check.eq(s.solution(3, new int[][]{{1, 1, 0}, {1, 1, 0}, {0, 0, 1}}), 2);
        Check.eq(s.solution(3, new int[][]{{1, 1, 0}, {1, 1, 1}, {0, 1, 1}}), 1);
        // 반례: 뒤 번호하고만 연결 (이웃을 node부터 보면 2가 나옴)
        Check.eq(s.solution(3, new int[][]{{1, 0, 1}, {0, 1, 1}, {1, 1, 1}}), 1);
        // 반례: n=1
        Check.eq(s.solution(1, new int[][]{{1}}), 1);

        Check.done();
    }
}
