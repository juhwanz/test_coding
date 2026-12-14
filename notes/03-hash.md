# 03 해시 (HashMap · HashSet)

[← 목차](README.md) · 교재 [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) 05 · 연습 `./drill freq-map`

## 한눈에

- 넣기·찾기·지우기가 **평균 O(1)**. "있나?", "몇 번?"을 빠르게
- 키가 작은 정수(0~100만)면 그냥 **배열**이 더 빠르다 (`int[] cnt`)
- 순서가 필요하면 `TreeMap`(정렬, O(log N)) 또는 `LinkedHashMap`(넣은 순서)

## 언제 쓰나

- 빈도 세기, 중복 제거, 이름 → 번호 바꾸기, "A에 있고 B에 없는 것"
- 2중 for로 "짝 찾기"를 하고 있다면 → 해시로 O(N)

## 템플릿

```java
// 빈도 세기 (셋 다 같은 뜻)
Map<String, Integer> cnt = new HashMap<>();
for (String s : arr) cnt.put(s, cnt.getOrDefault(s, 0) + 1);
for (String s : arr) cnt.merge(s, 1, Integer::sum);

// 키와 값 같이 보기
for (Map.Entry<String, Integer> e : cnt.entrySet()) {
    String k = e.getKey();
    int v = e.getValue();
}

// 값 기준으로 가장 많이 나온 키
String best = Collections.max(cnt.entrySet(), Map.Entry.comparingByValue()).getKey();

// 키 → 리스트 (그룹 묶기)
Map<String, List<Integer>> group = new HashMap<>();
group.computeIfAbsent(key, k -> new ArrayList<>()).add(x);

// 중복 제거 · 있나?
Set<Integer> set = new HashSet<>();
if (!set.add(x)) { /* 이미 있었다 */ }

// 알파벳 빈도: 배열이 더 간단
int[] freq = new int[26];
for (char c : s.toCharArray()) freq[c - 'a']++;
```

## TreeMap · TreeSet — 정렬된 상태를 유지하는 해시 대신

넣기·빼기·찾기가 O(log N)이지만 **키가 항상 정렬**되어 있어서 "x 이하 중 가장 큰 것"을 바로 찾는다.

```java
TreeSet<Integer> set = new TreeSet<>();
set.floor(x);      // x 이하 중 가장 큰 값 (없으면 null)
set.ceiling(x);    // x 이상 중 가장 작은 값
set.lower(x);      // x 미만 중 가장 큰 값
set.higher(x);     // x 초과 중 가장 작은 값
set.first(); set.last(); set.pollFirst(); set.pollLast();

// 중복이 있는 정렬 집합 = TreeMap<값, 개수> (이중우선순위큐)
TreeMap<Integer, Integer> tm = new TreeMap<>();
tm.merge(x, 1, Integer::sum);                       // 넣기
if (tm.merge(x, -1, Integer::sum) == 0) tm.remove(x); // 하나 빼기
tm.firstKey(); tm.lastKey();                        // 최솟값 · 최댓값 (비면 예외 → isEmpty 먼저)
tm.floorKey(x); tm.ceilingKey(x);
tm.headMap(x);  tm.tailMap(x, true);                // x 미만 · x 이상 부분 (보기만, O(log N))
```

| 필요한 것 | 쓸 것 |
| --- | --- |
| 최솟값만 계속 꺼내기 | `PriorityQueue` (더 빠름) |
| 최솟값과 최댓값을 둘 다 꺼내기 | `TreeMap<값, 개수>` |
| "x와 가장 가까운 값", "x 이후 첫 빈자리" | `TreeSet.floor` · `ceiling` |
| 키 순서대로 출력 | `TreeMap` |

- `floor` 등은 없으면 **null** → `int`에 바로 넣으면 NullPointerException
- 연습: [boj 7662 이중 우선순위 큐](https://www.acmicpc.net/problem/7662) · [pg 42628 이중우선순위큐](https://school.programmers.co.kr/learn/courses/30/lessons/42628)

## 함정

- `map.get(없는 키)`는 `null` → `int`에 바로 넣으면 NullPointerException. `getOrDefault`
- `Integer` 값끼리 `==` 비교 금지 (`.equals` 또는 `int`로 꺼내서)
- 반복 도중 `map.remove` 금지 (ConcurrentModificationException). `iterator.remove()`나 `removeIf`
- `HashMap` 순회 순서는 정해져 있지 않다. 정렬된 출력이 필요하면 `TreeMap`이나 키를 꺼내 정렬
- 배열을 키로 쓰면 주소로 비교된다 → `List<Integer>`나 `"r,c"` 문자열, `r * C + c` 정수로

## 🔴 내가 틀린 것

- [pg 42576 완주하지 못한 선수](../stage1/day2/pg42576/): 이름을 그대로 HashMap 키로 개수 세기. 키·값 같이 볼 땐 `entrySet()` → `getKey()`·`getValue()` (재풀이 혼자 성공)
- [boj 1157 단어 공부](../stage1/day1/boj1157/): 26칸 빈도 배열 + `ch - 'a'`

## 연습 문제

- stage2/A/u05: [boj 1764 듣보잡](https://www.acmicpc.net/problem/1764) · [pg 42578 의상](https://school.programmers.co.kr/learn/courses/30/lessons/42578) · [boj 1620 포켓몬 마스터](https://www.acmicpc.net/problem/1620) · [pg 1845 폰켓몬](https://school.programmers.co.kr/learn/courses/30/lessons/1845) · [pg 42577 전화번호 목록](https://school.programmers.co.kr/learn/courses/30/lessons/42577)

## 참고

- [HashMap](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/HashMap.html) · [TreeSet](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeSet.html) · [NavigableMap (floorKey 등)](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/NavigableMap.html) · [Map (merge, computeIfAbsent)](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Map.html) · [TreeMap](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/TreeMap.html)
- [USACO Guide — Sets & Maps](https://usaco.guide/bronze/intro-sets)
