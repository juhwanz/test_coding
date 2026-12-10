// 반 열린 구간 [lo, hi) ??? lo 포함, hi는 뺴기.

// 1. lower bound : target 이상인 값이 처음 나오는 위치. upper: target보다 큰.
// lower : 이상, upper : 초과.
static int lowerBound(int[] a, int target){
	int lo = 0, hi = a.length;
	while(lo < hi){
		int mid = lo + (hi - lo) / 2;
		if(a[mid] >= target){
			 hi = mid;	
		}
		// if(a[mid] > target) // upper bound;
		else lo = mid + 1;
	}
	return lo;
}

// 2. 매개변수 탐색, 최소 가능값 : ok가 처음 true 되는 값
static long firstTrue(long lo, long hi, LongPredicate ok){
	while(lo < hi){
		long mid = lo + (hi-lo) / 2;
		if(ok.test(mid)){
			hi = mid;
		}
		else lo = mid + 1;
	}
	return lo;
}

// 3. 매개변수 탐색 최대 가능값: ok가 마지막으로 true인 값
static long lastTrue(long lo, long hi, LongPredicate ok){
	while(lo < hi){
		long mid = lo + (hi - lo + 1) /2; // +1로 올림: 안 하면 lo+1==hi일 때 mid==lo → lo = mid가 제자리 → 무한 루프
		if(ok.test(mid)){
			lo = mid;
		}
		else hi = mid - 1;
	}
	return lo;
}
