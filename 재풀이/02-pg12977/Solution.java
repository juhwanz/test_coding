import java.util.*;

// 제출할 때는 이 파일 내용만 복사한다.
class Solution {
    public int solution(int[] nums) {
    	int cnt = 0;
        for(int i = 0; i< nums.length; i++){
        	for(int j = i+1; j< nums.length; j++){
        		for(int k = j+1; k< nums.length; k++){
        			if(isPrime(nums[i] + nums[j] + nums[k])){
        				cnt++;
        			}
        		}
        	}
        }
        return cnt;
    }
    static boolean isPrime(int num){
    	if(num<2) return false;
    	for(int i = 2; i*i<=num; i++){
    		if(num % i == 0) return false;
    	}
    	return true;
    }
}
