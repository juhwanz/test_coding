import java.util.*;

class Solution {
	public int solution(int[] scoville, int K){
		PriorityQueue<Long> min = new PriorityQueue<>();

		for(int s : scoville){
			min.offer((long) s);
		}

		int cnt = 0;
		
		while(true){
			if(min.peek() < K){
				min.offer(min.poll() + (min.poll() * 2));
				cnt++;
			}

			else if(min.peek() >= K){
				break;
			}

			if(min.size() < 2 && min.peek() < K){
				return -1;
			}	
		}

		return cnt;
	}
}
