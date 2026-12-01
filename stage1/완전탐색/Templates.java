public class Templates {
	static int n, r;
	static int[] arr;
	static int[] picked;      // 조합·순열: 고른 값 (길이 r)
	static boolean[] visited; // 순열: 이미 쓴 번호
	static boolean[] chosen;  // 부분집합: 넣었는지

	// 조합 nCr
	static void comb(int start, int depth){
		if(depth==r){
			return;
		}
		for(int i = start; i<n; i++){
			picked[depth] = arr[i];
			comb(i + 1, depth + 1);
		}
	}

	// 중복 조합
	static void combRep(int start, int depth){
		if(depth==r){
			return;
		}
		for(int i = start; i < n; i++){
			picked[depth] = arr[i];
			combRep(i, depth +1);
		}
	}

	// 순열 nPr
	static void perm(int depth){
		if(depth == r){
			return;
		}
		for(int i = 0; i<n; i++){
			if(visited[i]) continue;
			visited[i] = true;
			picked[depth] = arr[i];
			perm(depth+1);
			visited[i] = false;
		}
	}

	// 중복 순열 n^r
	static void permRep(int depth){
		if(depth==r){
			return;
		}
		for(int i = 0; i< n; i++){
			picked[depth] = arr[i];
			permRep(depth + 1);
		}
	}

	// 부분 집합 2^n
	static void subset(int idx){
		if(idx == n){
			return;
		}
		chosen[idx] = true;
		subset(idx + 1);
		chosen[idx] = false;
		subset(idx + 1);
	}

	public static void main(String[] args){
		arr = new int[]{1, 2, 3};
		n = arr.length;
		r = 2;

		// 호출 전에 배열부터 만든다
		picked = new int[r];
		visited = new boolean[n];
		chosen = new boolean[n];

		comb(0, 0);
		combRep(0, 0);
		perm(0);
		permRep(0);
		subset(0);
	}
}
