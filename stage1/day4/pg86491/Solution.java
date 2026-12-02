import java.util.*;

// 프로그래머스 문제 페이지의 solution 메서드 틀을 그대로 붙여 넣는다.
// 제출할 때는 이 파일 내용만 복사한다.
class Solution {
	static int maxW = 0;
	static int maxH = 0;
	public int solution(int[][] sizes) {

		int n = sizes.length;

		for(int i = 0; i<n; i++){
			if(sizes[i][0] < sizes[i][1]){
				int tmp = sizes[i][1];
				sizes[i][1] = sizes[i][0];
				sizes[i][0] = tmp;
			}
		}

		for(int i = 0; i< n; i++){
			if(maxW < sizes[i][0]){
				maxW = sizes[i][0];
			}
			if(maxH < sizes[i][1]){
				maxH = sizes[i][1];
			}
		}

		return maxH * maxW;
		
    }
}
