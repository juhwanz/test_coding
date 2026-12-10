// BFS
static void dfs(int v){
	visited[v] = true;
	for(int next : g[v]){
		if(!viisted[v]){
			dfs(next);
		}
	}
}

// bfs
