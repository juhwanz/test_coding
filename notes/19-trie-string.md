# 19 트라이 · 문자열 알고리즘

[← 목차](README.md) · 교재 [3단계](https://app.notion.com/p/4236a9dfffa481a08827f029a4471207) 08

## 한눈에

- **트라이**: 문자열을 글자 단위 트리로 저장. 찾기·접두사 개수 세기가 O(문자열 길이)
- 그냥 "있나?"면 **`HashSet<String>`이 더 간단**하다. 트라이는 **접두사**를 물을 때
- **KMP**: 긴 글 T에서 패턴 P가 나오는 위치를 O(|T| + |P|). `indexOf`로 충분한지 먼저 본다

## 언제 무엇을

| 문제 | 쓸 것 |
| --- | --- |
| 문자열 집합에 있나 (boj 14425) | `HashSet` |
| 접두사가 같은 단어 수 · "fro??" 같은 접두 검색 (pg 60060) | 트라이 (+ 노드에 개수) |
| 한 번호가 다른 번호의 접두사인가 (pg 42577) | 정렬 후 옆과 `startsWith` 또는 해시 |
| 긴 글에서 패턴 위치를 모두 (길이 100만) | KMP |
| 짧은 글 한두 번 찾기 | `indexOf`, `contains` |

## 템플릿 — 트라이 (소문자)

```java
static class Node {
    Node[] next = new Node[26];
    boolean end;          // 여기서 끝나는 단어가 있나
    int count;            // 이 노드를 지나는 단어 수 (접두사 개수)
}
static Node root = new Node();

static void insert(String s) {
    Node cur = root;
    for (char c : s.toCharArray()) {
        int i = c - 'a';
        if (cur.next[i] == null) cur.next[i] = new Node();
        cur = cur.next[i];
        cur.count++;
    }
    cur.end = true;
}

static boolean contains(String s) {
    Node cur = root;
    for (char c : s.toCharArray()) {
        cur = cur.next[c - 'a'];
        if (cur == null) return false;
    }
    return cur.end;       // "ap"는 "apple"의 접두사일 뿐 단어가 아니다
}

static int prefixCount(String p) {
    Node cur = root;
    for (char c : p.toCharArray()) {
        cur = cur.next[c - 'a'];
        if (cur == null) return 0;
    }
    return cur.count;
}
```

가사 검색: 길이별로 트라이를 따로 두고, `"????o"`처럼 앞이 `?`면 **뒤집은 단어**의 트라이에서 찾는다.

## 템플릿 — KMP

```java
// pi[i] = p[0..i]에서 "접두사 == 접미사"인 가장 긴 길이 (전체 제외)
static int[] failure(String p) {
    int[] pi = new int[p.length()];
    for (int i = 1, j = 0; i < p.length(); i++) {
        while (j > 0 && p.charAt(i) != p.charAt(j)) j = pi[j - 1];
        if (p.charAt(i) == p.charAt(j)) pi[i] = ++j;
    }
    return pi;
}

static List<Integer> search(String t, String p) {      // p가 나오는 시작 위치 전부
    int[] pi = failure(p);
    List<Integer> res = new ArrayList<>();
    for (int i = 0, j = 0; i < t.length(); i++) {
        while (j > 0 && t.charAt(i) != p.charAt(j)) j = pi[j - 1];
        if (t.charAt(i) == p.charAt(j)) {
            if (j == p.length() - 1) { res.add(i - j); j = pi[j]; }
            else j++;
        }
    }
    return res;
}
```

## 함정

- 트라이 노드를 `Node[26]`로 만들면 노드가 많을 때 메모리가 크다 (100만 노드 × 26칸). 글자 종류가 많으면 `HashMap<Character, Node>`
- 트라이 `contains`는 마지막에 `end` 확인 (접두사와 단어 구분)
- `String.indexOf`·`contains`는 최악 O(N·M)이지만 보통은 충분히 빠르다. 길이 100만 × 여러 번이면 KMP
- 반복문에서 `s.substring(...)`을 계속 만들면 그 자체가 O(길이)

## 연습 문제

- stage3/u08: [boj 14425 문자열 집합](https://www.acmicpc.net/problem/14425) · [pg 60060 가사 검색](https://school.programmers.co.kr/learn/courses/30/lessons/60060)
- stage2/A/u05: [pg 42577 전화번호 목록](https://school.programmers.co.kr/learn/courses/30/lessons/42577)
- 더 해 보기: [boj 1786 찾기](https://www.acmicpc.net/problem/1786) (KMP 기본)

## 참고

- [cp-algorithms — Prefix function (KMP)](https://cp-algorithms.com/string/prefix-function.html) · [Aho-Corasick (트라이 설명 포함)](https://cp-algorithms.com/string/aho_corasick.html)
- [String (indexOf, startsWith)](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/String.html)
