Deque<Integer> stack = new ArrayDeque<Integer>();
stack.push(0);
stack.pop();

Queue<Integer> q = new ArrayDeque<Integer>();
q.offer(0);
q.poll();

Deque<Integer> dq = new ArrayDeque<Integer>();
dq.offer(0);
dq.push(0);
dq.offerFirst(0);
dq.offerLast(0);
dq.pollFirst();
dq.pollLast();
