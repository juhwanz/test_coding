# 04 스택 · 큐 · 덱

[← 목차](README.md) · 교재 [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) 06 · 연습 `./drill parens`

## 한눈에

- **스택**: 나중에 넣은 것이 먼저 (LIFO). 괄호 짝, "직전 것과 비교", 되돌리기
- **큐**: 먼저 넣은 것이 먼저 (FIFO). 줄 서기, BFS
- 셋 다 **`ArrayDeque`** 하나로. `Stack` 클래스·`LinkedList`는 느리거나 오래된 방식

## 템플릿

```java
// 스택
Deque<Integer> stack = new ArrayDeque<>();
stack.push(x);          // 맨 위에 넣기
stack.peek();           // 맨 위 보기 (비면 null)
stack.pop();            // 맨 위 꺼내기 (비면 예외)

// 큐
Queue<Integer> q = new ArrayDeque<>();
q.offer(x);             // 뒤에 넣기
q.peek();               // 앞 보기 (비면 null)
q.poll();               // 앞 꺼내기 (비면 null)

// 덱: 앞뒤 모두
Deque<Integer> dq = new ArrayDeque<>();
dq.offerFirst(x); dq.offerLast(x);
dq.pollFirst();   dq.pollLast();
dq.peekFirst();   dq.peekLast();
```

### 괄호 검사

```java
Deque<Character> st = new ArrayDeque<>();
for (char c : s.toCharArray()) {
    if (c == '(') st.push(c);
    else {
        if (st.isEmpty()) return false;   // 짝 없는 ')'
        st.pop();
    }
}
return st.isEmpty();
```

### 단조 스택 — "오른쪽에서 처음 나오는 더 큰 값" O(N)

```java
int[] ans = new int[n];
Arrays.fill(ans, -1);
Deque<Integer> st = new ArrayDeque<>();          // 인덱스를 넣는다
for (int i = 0; i < n; i++) {
    while (!st.isEmpty() && a[st.peek()] < a[i]) ans[st.pop()] = a[i];
    st.push(i);
}
```

주식가격(pg 42584)·오큰수(boj 17298)·탑(boj 2493)이 이 모양.

## 함정

- `ArrayDeque`에는 `null`을 넣을 수 없다
- `pop()`·`remove()`는 비어 있으면 **예외**, `poll()`·`peek()`은 **null**. 먼저 `isEmpty()`
- `Stack<Integer>`의 `peek() == peek()`처럼 `Integer`끼리 `==` 비교 금지
- 큐로 "회전"(앞에서 빼서 뒤에 넣기)은 `q.offer(q.poll())`

## 내 문제

- [pg 12909 올바른 괄호](../stage1/day3/pg12909/) 혼자 성공 — 짝 없는 `)`도 스택에 넣고 마지막에 비었는지만 확인하는 방식으로 풂

## 연습 문제

- stage2/A/u06: [boj 18258 큐 2](https://www.acmicpc.net/problem/18258) · [pg 42586 기능개발](https://school.programmers.co.kr/learn/courses/30/lessons/42586) · [boj 9012 괄호](https://www.acmicpc.net/problem/9012) · [boj 1021 회전하는 큐](https://www.acmicpc.net/problem/1021) · [pg 42587 프로세스](https://school.programmers.co.kr/learn/courses/30/lessons/42587) · [pg 42584 주식가격](https://school.programmers.co.kr/learn/courses/30/lessons/42584)

## 참고

- [ArrayDeque](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayDeque.html) (공식 문서도 "스택은 Stack보다, 큐는 LinkedList보다 빠르다"고 적혀 있다)
