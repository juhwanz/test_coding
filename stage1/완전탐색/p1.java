static void comb(int start, int depth){
	if(depth == r){
		return;
	}
	for(int i = start, i<n; i++){
		picked[depth] = arr[i];
		comb(i+1,depth+1);
	}
}

static void combRef(int start, int depth){
	if(depth == r){
		return;
	}
	for(int i = start; i<n; i++){
		picked[depth] = arr[i];
		comb(i, depth+1);
	}
}

static void perm(int depth){
	if(depth == r){
		return;
	}
	for(int i = 0; i<n; i++){
		visited[i] = true;
		picked[depth] = arr[i];
		perm(depth+1);
		visited[i] = false;
	}
}

static void permRef(int depth){
	if(depth==r){
		return;
	}
	for(int i = 0; i<n;i++){
		picked[depth] = arr[i];
		permRef(depth + 1);
	}
}

static void subset(int idx){
	if(idx == n){
		return;
	}

	chosen[idx] = true;
	subset(idx + 1);
	chosen[idx] = false;
	subset(idx + 1);
}
