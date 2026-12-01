// nC3
// 1, 반복
for(int i = 0; i<n;i++){
	for(int j = i +1; j < n ; j++){
		for(int k = j+1; j< n; j++){
			
		}
	}
}
// 2. 재귀 nCr | depth : 지금 까지 고른 개
static void comb(int start, int depth){
	if(depth == r){
		return;
	}

	for(int i = start, i<n ; i++){
		picked[depth] = arr[i];
		comb(i+1, depth +1);
		comb(i, depth+1); // 중복 조합
	}
}
