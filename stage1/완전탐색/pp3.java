PriorityQueue<Integer> pq = new PriorirtyQueue<>();

for(int x : a){
	pq.offer(x);
	if(pq.size() > k)
		pq.poll();
}
