# 01 Java 기본기 (입출력 · 문자 · 숫자)

[← 목차](README.md) · 교재 [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) 02·03

## 한눈에

- 입력은 `BufferedReader` + `StringTokenizer`, 출력은 `StringBuilder`에 모아 한 번에
- `char`는 숫자다. `'a' + 1`은 `int` 98 → 글자로 쓰려면 `(char)`
- 합·곱이 21억(2³¹−1)을 넘을 수 있으면 `long`

## 템플릿 — 백준 입출력

```java
import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());              // 한 줄에 수 하나

        StringTokenizer st = new StringTokenizer(br.readLine()); // 한 줄에 여러 개
        int[] a = new int[N];
        for (int i = 0; i < N; i++) a[i] = Integer.parseInt(st.nextToken());

        char[][] grid = new char[N][];                        // 공백 없는 격자 "10110"
        for (int i = 0; i < N; i++) grid[i] = br.readLine().toCharArray();

        sb.append(answer).append('\n');
        System.out.print(sb);
    }
}
```

- 입력 줄 수를 모를 때: `String line; while ((line = br.readLine()) != null && !line.isEmpty()) { ... }`
- 격자 숫자 한 칸: `grid[i][j] - '0'` (`substring`+`parseInt`보다 빠르고 짧다)

## 문자 · 문자열

| 하고 싶은 것 | 코드 |
| --- | --- |
| 숫자 문자 → 수 | `c - '0'` |
| 소문자 → 칸 번호 0~25 | `c - 'a'` |
| 칸 번호 → 대문자 | `(char) (i + 'A')` (괄호 전체를 형변환) |
| 대소문자 판별 | `Character.isUpperCase(c)`, `Character.isDigit(c)`, `Character.isLetter(c)` |
| 문자열 뒤집기 | `new StringBuilder(s).reverse().toString()` |
| 문자열 비교 | `a.equals(b)` (`==`는 주소 비교) · 사전순 `a.compareTo(b)` |
| 수 ↔ 문자열 | `String.valueOf(n)`, `Integer.parseInt(s)`, `Long.parseLong(s)` |
| 진법 | `Integer.toString(n, 2)`, `Integer.parseInt("101", 2)` |
| 나누기 | `s.split(" ")` (정규식), 글자 배열 `s.toCharArray()` |

## 숫자

| 주의 | 내용 |
| --- | --- |
| int 범위 | ±21억 (2,147,483,647). `10만 × 10만` = 100억 → `long` |
| 곱하기 넘침 | `(long) a * b` — 곱하기 **전에** 형변환 (`(long)(a * b)`는 이미 넘친 뒤) |
| 최솟값 시작 | 최댓값을 구할 땐 `Integer.MIN_VALUE`로 시작 (값에 음수가 있으면 0은 틀림) |
| 나눗셈 | 정수끼리는 버림. 올림은 `(a + b - 1) / b` (양수일 때) |
| 나머지 음수 | `-7 % 3 == -1` → 양수로 `((x % m) + m) % m` |
| 비교 | `Integer`끼리 `==` 금지 (128 이상에서 틀림). `.equals()` 또는 `int`로 |
| 절댓값 함정 | `Math.abs(Integer.MIN_VALUE)`는 음수 그대로 |

## 백준 vs 프로그래머스

| | 백준 | 프로그래머스 |
| --- | --- | --- |
| 파일 | `public class Main` + `main` | `class Solution` + `solution` |
| 답 | **출력**한다 (`main`에서 `return` 값 불가) | **return**한다 |
| static 변수 | 한 번 실행이라 괜찮다 | 테스트마다 재사용될 수 있어 `solution` 시작에서 **초기화** |

## 🔴 내가 틀린 것

- [boj 1157](../stage1/day1/boj1157/): `num + 'a'`가 `int`라 숫자로 출력됨 → `(char) (num + 'A')`. 백준 `main`에서 `return "?"` 불가
- [boj 2798](../stage1/day4/boj2798/): 한 줄에 있는 카드를 줄마다 읽음 → `StringTokenizer` 하나로
- [pg 87946](../stage1/day4/pg87946/): static `max`를 `solution` 시작에서 초기화 안 함
- [pg 42626](../stage1/day3/pg42626/): 섞은 값 `a + b*2`가 int를 넘을 수 있음
- [boj 2559](../stage1/day6/boj2559/): 온도가 음수일 수 있는데 max를 0으로 시작

## 연습 문제

- stage2/A/u02: [boj 15552 빠른 A+B](https://www.acmicpc.net/problem/15552) · [boj 11720 숫자의 합](https://www.acmicpc.net/problem/11720)
- stage2/A/u03: [boj 1316 그룹 단어 체커](https://www.acmicpc.net/problem/1316) · [pg 17682 다트 게임](https://school.programmers.co.kr/learn/courses/30/lessons/17682)

## 참고

- [BufferedReader](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/io/BufferedReader.html) · [StringTokenizer](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/StringTokenizer.html) · [StringBuilder](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/StringBuilder.html)
- [String](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/String.html) · [Character](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Character.html) · [Math](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Math.html)
- [JLS 5장 형변환 (char + int가 int가 되는 이유)](https://docs.oracle.com/javase/specs/jls/se17/html/jls-5.html)
