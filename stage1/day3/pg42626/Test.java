// 문제 페이지의 입출력 예를 옮겨 적는다. 제출하지 않는 파일.
// 예: Check.eq(new Solution().solution(new int[]{1, 2, 3}, 2), 5);
// 반환형이 long이면 기대값에 L을 붙인다 (5L). 배열은 new int[]{...}로 적는다.
public class Test {
    public static void main(String[] args) {
        Solution s = new Solution();

        Check.eq(s.solution(new int[]{1, 2, 3, 9, 10, 12}, 7), 2);

        // 반례: 처음부터 모두 K 초과
        Check.eq(s.solution(new int[]{10, 10}, 7), 0);
        // 반례: K = 0
        Check.eq(s.solution(new int[]{0, 0}, 0), 0);
        // 반례: 아무리 섞어도 안 됨
        Check.eq(s.solution(new int[]{0, 0}, 1), -1);
        // 반례: 섞어서 마지막 하나가 남았는데 그게 K 이상
        Check.eq(s.solution(new int[]{1, 2}, 3), 1);
        // 반례: 최대 길이 1,000,000, 모두 0
        Check.eq(s.solution(new int[1000000], 1), -1);
        // 반례: int 넘침 (1,000,000 x 128개 → 729,000,000 두 개를 섞으면 21억 넘음)
        int[] big = new int[128];
        java.util.Arrays.fill(big, 1000000);
        Check.eq(s.solution(big, 1000000000), 127);
        // 반례: 가장 작은 값이 K와 딱 같음 (무한 반복 위험이라 맨 끝에 둠)
        Check.eq(s.solution(new int[]{7, 8}, 7), 0);

        Check.done();
    }
}
