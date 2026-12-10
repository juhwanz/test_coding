int[] dist = new dist[MAX + 1];

Arrays.fill(dist, Integer.MAX_VALUE);

Deque<Integer> pq = new ArrayDeque<>();

dist[s] = 0;
dq.offer(s);

while(!dq.isEmpty()){
	int x = dq.pollFirst();
	int y = x * 2;
	if(y<=MAX && dist[y] > dist[x]){
		dist[y] = dist[x];
		dq.offerFirst(y);
	}

	
}
