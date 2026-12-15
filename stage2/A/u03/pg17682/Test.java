// 문제 페이지의 입출력 예를 옮겨 적는다. 제출하지 않는 파일.
// 예: Check.eq(new Solution().solution(new int[]{1, 2, 3}, 2), 5);
// 반환형이 long이면 기대값에 L을 붙인다 (5L). 배열은 new int[]{...}로 적는다.
public class Test {
    public static void main(String[] args) {
        Solution s = new Solution();

        Check.eq(s.solution("1S2D*3T"), 37);
        Check.eq(s.solution("1D2S#10S"), 9);
        Check.eq(s.solution("1D2S0T"), 3);
        Check.eq(s.solution("1S*2T*3S"), 23);
        Check.eq(s.solution("1D#2S*3S"), 5);
        Check.eq(s.solution("1T2D3D#"), -4);
        Check.eq(s.solution("1D2S3T*"), 59);

        Check.done();
    }
}
