// 문제 페이지의 입출력 예를 옮겨 적는다. 제출하지 않는 파일.
// 예: Check.eq(new Solution().solution(new int[]{1, 2, 3}, 2), 5);
// 반환형이 long이면 기대값에 L을 붙인다 (5L). 배열은 new int[]{...}로 적는다.
public class Test {
    public static void main(String[] args) {
        Solution s = new Solution();

        Check.eq(s.solution(new String[]{"leo", "kiki", "eden"}, new String[]{"eden", "kiki"}), "leo");
        Check.eq(s.solution(new String[]{"marina", "josipa", "nikola", "vinko", "filipa"}, new String[]{"josipa", "filipa", "marina", "nikola"}), "vinko");
        Check.eq(s.solution(new String[]{"mislav", "stanko", "mislav", "ana"}, new String[]{"stanko", "ana", "mislav"}), "mislav");

        // 반례: 참가자 1명, completion 빈 배열
        Check.eq(s.solution(new String[]{"a"}, new String[]{}), "a");
        // 반례: 모두 동명이인
        Check.eq(s.solution(new String[]{"a", "a", "a"}, new String[]{"a", "a"}), "a");
        // 반례: 이름 길이 20, 마지막에 완주 못 한 사람
        Check.eq(s.solution(new String[]{"bbbbbbbbbbbbbbbbbbbb", "aaaaaaaaaaaaaaaaaaaa"}, new String[]{"bbbbbbbbbbbbbbbbbbbb"}), "aaaaaaaaaaaaaaaaaaaa");

        Check.done();
    }
}
