// 문제 페이지의 입출력 예를 옮겨 적는다. 제출하지 않는 파일.
// 예: Check.eq(new Solution().solution(new int[]{1, 2, 3}, 2), 5);
// 반환형이 long이면 기대값에 L을 붙인다 (5L). 배열은 new int[]{...}로 적는다.
public class Test {
    public static void main(String[] args) {
        Solution s = new Solution();

        Check.eq(s.solution("()()"), true);
        Check.eq(s.solution("(())()"), true);
        Check.eq(s.solution(")()("), false);
        Check.eq(s.solution("(()("), false);

        // 반례: 길이 1
        Check.eq(s.solution("("), false);
        Check.eq(s.solution(")"), false);
        // 반례: 닫는 괄호가 먼저 남는 경우 / 여는 괄호가 남는 경우
        Check.eq(s.solution("())("), false);
        Check.eq(s.solution("(()"), false);
        Check.eq(s.solution("())()"), false);
        // 반례: 최대 길이 100,000
        Check.eq(s.solution("(".repeat(50000) + ")".repeat(50000)), true);
        Check.eq(s.solution("()".repeat(50000)), true);
        Check.eq(s.solution(")".repeat(100000)), false);
        Check.eq(s.solution("(".repeat(99999) + ")"), false);

        Check.done();
    }
}
