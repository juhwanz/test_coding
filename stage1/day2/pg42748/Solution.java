import java.util.*;
class Solution {
	public int[] solution(int[] array, int[][] commands) {

		int[] answer = new int[commands.length];
		int id = 0;
		for(int[] com : commands){
			int i = com[0]-1;
			int j = com[1];
			int[] ar = new int[j-i];
			int idx = 0;
			for(int d = i; d<j; d++){
				ar[idx++] = array[d];
			}
			Arrays.sort(ar);

			answer[id++] = ar[com[2]-1];
			
		}

		return answer;
    }
}
