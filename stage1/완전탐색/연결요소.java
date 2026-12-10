int solution(int n, int[][] computers){
	boolean[] seen = new boolean[n];
	int count = 0;
	for(int i = 0; i<n;i++){
		if(!seen[i]){
			count++;
			dfs(i, computers, seen);
		}
	}
}

void dfs(int v, int[][] adj, boolean[] seen){
	seen[v] = true;
	for(int u = 0; u<adj.length; j++){
		
	}
}
