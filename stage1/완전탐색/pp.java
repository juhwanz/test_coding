// 조합
static void comb(int start, int depth){
	if(depth == n){
		return;
	}
	for(int i = start; i < n ; i++){
		picked[depth] = arr[i];
		comb(i+1, depth+1);
	}
}

// 중복 조합
static void combRef(int start, int depth){
	if(depth == n){
		return;
	}
	for(int i = start; i< n; i++){
		picked[depth] = arr[i];
		combRef(i, depth + 1);
	}
}

static void perm(int depth){
	if(depth == n ){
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
	if(depth== n){
		return;
	}
	for(int i = 0; i<n; i++){
		picked[depth] = arr[i];
		perm(depth+1);
	}
}


------------------------------------------------
// 그래프 (인접 리스트)
List<Integer>[] g = new ArrayList[n+1];
for(int i = 1; i<=n ;i++) g[i] = new ArrayList<>();

// DFS
static void dfs(int v){
	visited[v] = true;
	for(int next : g[i]){
		if(!visited[next]){
			dfs(next);
		}
	}
}

// bfs
ㅂㅂㅂㅂㅂ
