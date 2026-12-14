# 02 정렬

[← 목차](README.md) · 교재 [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) 04 · 연습 `./drill sort-points`

## 한눈에

- `Arrays.sort` / `Collections.sort` = O(N log N). 직접 구현할 일은 거의 없다
- 기준이 여러 개면 **Comparator**: 첫 기준이 같을 때만 다음 기준
- 비교는 `a - b` 대신 **`Integer.compare(a, b)`** (뺄셈은 넘칠 수 있다)

## 언제 쓰나

- "~순으로, 같으면 ~순으로" · K번째 수 · 중복 찾기(정렬 후 옆과 비교)
- 그리디·이분 탐색·투 포인터의 **준비 단계**

## 템플릿

```java
int[] a = {5, 2, 9};
Arrays.sort(a);                                  // 오름차순 (int[]는 내림차순 옵션 없음)
Arrays.sort(a, from, to);                        // [from, to) 부분만

Integer[] b = {5, 2, 9};
Arrays.sort(b, Collections.reverseOrder());      // 내림차순은 Integer[]·List에서만

// 2차원: x 내림차순, 같으면 y 오름차순
int[][] p = {{1, 2}, {3, 4}};
Arrays.sort(p, (x, y) -> x[0] != y[0] ? Integer.compare(y[0], x[0])
                                      : Integer.compare(x[1], y[1]));

// Comparator 연결 (객체·리스트)
list.sort(Comparator.comparingInt((int[] x) -> x[0]).thenComparingInt(x -> x[1]));

// 문자열: 길이 순, 같으면 사전 순
Arrays.sort(words, (s, t) -> s.length() != t.length()
        ? Integer.compare(s.length(), t.length()) : s.compareTo(t));

// 이어 붙여 가장 큰 수 (pg 42746)
Arrays.sort(strs, (s, t) -> (t + s).compareTo(s + t));
```

- `int[]` 내림차순이 필요하면: 오름차순 정렬 후 뒤에서부터 읽는다
- 범위가 작은 정수(예: −100만 ~ 100만)는 **계수 정렬**(개수 배열)로 O(N + 범위)

## 좌표 압축

값의 범위는 크지만(−10억 ~ 10억) 서로 다른 값은 적을 때(≤ 100만), 값을 **크기 순위 0, 1, 2, …**로 바꾼다. 배열 인덱스·펜윅 트리에 넣으려고 쓴다.

```java
int[] sorted = Arrays.stream(a).distinct().sorted().toArray();   // 중복 제거 + 정렬
int[] comp = new int[a.length];
for (int i = 0; i < a.length; i++)
    comp[i] = Arrays.binarySearch(sorted, a[i]);                  // 순위 (0부터)
// 예) a = {1000000000, -5, 7, -5} → comp = {2, 0, 1, 0}
```

- 해시 버전: 정렬한 뒤 `map.putIfAbsent(v, map.size())`
- 연습: [boj 18870 좌표 압축](https://www.acmicpc.net/problem/18870)

## 함정

- `(x, y) -> x - y`는 `Integer.MIN_VALUE` 근처에서 넘쳐 순서가 뒤집힌다
- `Arrays.sort`는 기본형(`int[]`)에 듀얼 피벗 퀵정렬, 객체(`Integer[]`)에 TimSort(안정 정렬). Java 11 이하에서는 `int[]` 정렬이 최악 O(N²)이라 백준 저격 데이터에 걸릴 수 있다 → 채점 언어가 Java 11이면 `Integer[]`나 `List`로 정렬 (Java 14부터는 힙 정렬로 바꿔서 막는다)
- 안정 정렬이 필요할 때(같은 값은 입력 순서 유지, 예: boj 10814 나이순 정렬)는 객체 정렬이 안정적이다
- `Arrays.sort`는 원본을 바꾼다. 원본이 필요하면 `a.clone()`

## 내 문제

- [pg 42748 K번째수](../stage1/day2/pg42748/) 혼자 성공 · [boj 2751 수 정렬하기 2](../stage1/day2/boj2751/) 혼자 성공

## 연습 문제

- stage2/A/u04: [boj 11650 좌표 정렬하기](https://www.acmicpc.net/problem/11650) · [pg 42746 가장 큰 수](https://school.programmers.co.kr/learn/courses/30/lessons/42746) · [boj 1181 단어 정렬](https://www.acmicpc.net/problem/1181) · [boj 10814 나이순 정렬](https://www.acmicpc.net/problem/10814) · [pg 42747 H-Index](https://school.programmers.co.kr/learn/courses/30/lessons/42747)

## 참고

- [Arrays](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Arrays.html) · [Comparator](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Comparator.html) · [Collections](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Collections.html)
- [USACO Guide — Intro to Sorting](https://usaco.guide/bronze/intro-sorting) · [Custom Comparators](https://usaco.guide/silver/sorting-custom)
