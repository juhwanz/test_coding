int count = 0;
int L = nums.length;

for(int i = 0; i< L; i++){
	for(int j = i; j<L; j++){
		for(int k = j; k<L;k++){
			if(isPrime(nums[i] + nums[j]+nums[k]))
			count++;
		}
	}
}
return count;

static boolean isPrime(int num){
	if(num < 2) return false;
	for(int i = 2; i*i <= num; i++){
		if(num%i == 0 ) return false;
	}
	return true;
}
