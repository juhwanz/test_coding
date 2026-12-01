import java.util.*;
class Solution {
    boolean solution(String s) {
        Deque<Character> stk = new ArrayDeque<>();
		
		char[] ch = s.toCharArray();

		for(char c : ch){
			if(stk.isEmpty()){
				stk.push(c);
			}	
			else{
				if(stk.peek() == '(' && c == ')'){
					stk.pop();
				}
				else{
					stk.push(c);
				}
			}
		}

		return stk.isEmpty() ? true : false;
    }
}
