import java.util.*;

// 제출할 때는 이 파일 내용만 복사한다.
class Solution {
    public String solution(String[] participant, String[] completion) {
        HashMap<String, Integer> hm = new HashMap<>();

        for(int i = 0; i< participant.length; i++){
        	hm.put(participant[i], hm.getOrDefault(participant[i], 0) +1);
        }

        for(String s : completion){
        	hm.put(s, hm.get(s) -1 );
        }

        for(var e : hm.entrySet()){
        	if(e.getValue() > 0){
        		return e.getKey();
        	}
        }
        return "";
    }
}
