import java.util.*;

// 프로그래머스 문제 페이지의 solution 메서드 틀을 그대로 붙여 넣는다.
// 제출할 때는 이 파일 내용만 복사한다.
class Solution {
	public String solution(String[] participant, String[] completion){
		HashMap<String, Integer> hm = new HashMap<>();

		for(String p : participant){
			hm.put(p,hm.getOrDefault(p,0)+1);
		}
		for(String c : completion){
			if(hm.containsKey(c)){
				hm.put(c, hm.getOrDefault(c,0) -1);
			}
		}
		String s = "";
		for(Map.Entry<String, Integer> e : hm.entrySet()){
			if(e.getValue() != 0){
				s = e.getKey();
			}			
		}

		return s;
	}
}
