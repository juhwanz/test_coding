int[] ans = new int[n];

Arrays.fill(ans, -1);

Deque<Integer> st = new ArrayDeque<>();

for(int i = 0; i<n; i++){
	while(!st.isEmpty() && a[st.peek()] < a[i])
		ans[st.pop()] = a[i];
	st.push();
}

PriorityQueue<Integer> min = new PriorityQueue<>();
PrirortyQueue<Integer> max = new PrirortyQueue<>(Comporator.reverseOrder());
PrirortyQueue<Integer> pq = new PrirortyQueue<>( (a,b) -> Integer.parseInt(a,b));
