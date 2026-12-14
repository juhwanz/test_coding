# 20 문자열 파싱 구현 (카카오식)

[← 목차](README.md) · 교재 [3단계](https://app.notion.com/p/4236a9dfffa481a08827f029a4471207) 01 · 함께 보기 [01 Java 기본기](01-java-basics.md) · [16 구현](16-implementation.md)

## 한눈에

- 기업 코테 1~2번 문제는 대부분 **알고리즘이 아니라 문자열을 잘라서 규칙대로 처리**하는 문제
- 순서: ① 입력을 **자료구조로 바꾸기**(파싱) ② 규칙 적용 ③ 출력 형식 맞추기. 셋을 메서드로 나눈다
- 시간·날짜는 **전부 분(또는 초) 정수로** 바꿔서 계산하고, 출력할 때만 다시 문자열로

## 자르기

| 입력 | 코드 | 결과 |
| --- | --- | --- |
| `"05:34 5961 IN"` | `s.split(" ")` | `["05:34", "5961", "IN"]` |
| `"a  b"` (공백 여러 개) | `s.trim().split("\\s+")` | `["a", "b"]` |
| `"a,,b,"` | `s.split(",")` | `["a", "", "b"]` (**끝의 빈칸은 사라진다**) |
| `"a,,b,"` | `s.split(",", -1)` | `["a", "", "b", ""]` |
| `"1.2.3"` | `s.split("\\.")` | `.`, `\|`, `*`, `+`, `?`는 정규식 특수 문자 → `\\` |
| `"{{2},{2,1}}"` | `s.substring(2, s.length() - 2).split("\\},\\{")` | `["2", "2,1"]` |

## 시간 · 날짜

```java
// "HH:MM" → 분
static int toMin(String t) {
    String[] p = t.split(":");
    return Integer.parseInt(p[0]) * 60 + Integer.parseInt(p[1]);
}
// 분 → "HH:MM"
String s = String.format("%02d:%02d", m / 60, m % 60);

// "2022.05.19" → 일 수 (한 달 28일 같은 문제 규칙대로)
String[] d = date.split("\\.");
int days = Integer.parseInt(d[0]) * 12 * 28 + (Integer.parseInt(d[1]) - 1) * 28 + Integer.parseInt(d[2]);
```

- 올림 나눗셈 (주차 요금 단위 시간): `(x + unit - 1) / unit` 또는 `(int) Math.ceil((double) x / unit)`
- 실제 달력(윤년 등)이 필요하면 `java.time.LocalDate`, `ChronoUnit.DAYS.between(a, b)`

## 쌓아서 만들기

```java
StringBuilder sb = new StringBuilder();
sb.append(cnt).append(word);        // 반복문 안에서 String + 는 매번 새 문자열
sb.reverse(); sb.insert(0, 'x'); sb.deleteCharAt(sb.length() - 1); sb.setLength(0);
String.join(",", list);             // 리스트를 구분자로 잇기
```

## 템플릿 — 같은 길이로 잘라 압축 (pg 60057 모양)

```java
int best = s.length();
for (int len = 1; len <= s.length() / 2; len++) {
    StringBuilder sb = new StringBuilder();
    String prev = s.substring(0, len);
    int cnt = 1;
    for (int i = len; i < s.length(); i += len) {
        String cur = s.substring(i, Math.min(i + len, s.length()));   // 마지막 조각은 짧을 수 있다
        if (cur.equals(prev)) cnt++;
        else {
            if (cnt > 1) sb.append(cnt);
            sb.append(prev);
            prev = cur; cnt = 1;
        }
    }
    if (cnt > 1) sb.append(cnt);
    sb.append(prev);                                                  // 마지막 묶음 빼먹지 않기
    best = Math.min(best, sb.length());
}
```

## 정규식 (짧게)

| 하고 싶은 것 | 코드 |
| --- | --- |
| 허용된 글자만 남기기 | `s.replaceAll("[^a-z0-9\\-_.]", "")` |
| 같은 글자 연속을 하나로 | `s.replaceAll("\\.{2,}", ".")` |
| 숫자만 | `s.matches("\\d+")` |
| 글자 하나씩 분류 | `Character.isDigit(c)`, `isLetter(c)` — 정규식보다 이쪽이 실수가 적다 |

## 기록 정리 패턴 (입출차 · 로그)

```java
Map<String, Integer> inTime = new HashMap<>();      // 차 번호 → 들어온 시각
Map<String, Integer> total = new TreeMap<>();       // 차 번호 → 누적 시간 (번호순 출력이면 TreeMap)
for (String r : records) {
    String[] p = r.split(" ");
    int t = toMin(p[0]);
    if (p[2].equals("IN")) inTime.put(p[1], t);
    else total.merge(p[1], t - inTime.remove(p[1]), Integer::sum);
}
for (String car : inTime.keySet())                  // 안 나간 차는 23:59에 나간 것으로
    total.merge(car, toMin("23:59") - inTime.get(car), Integer::sum);
```

## 함정

- `split`의 인자는 **정규식**이다 (`"."`, `"|"`는 그대로 쓰면 틀림)
- `split`은 끝의 빈 문자열을 버린다 → 빈칸 개수가 중요하면 `s.split(",", -1)`
- 문자열 비교는 `equals`. `==`는 대부분 틀린다
- 출력 형식(앞자리 0, 정렬 순서, 대소문자)을 예시와 한 글자씩 비교
- 문제의 특별 규칙(한 달은 28일, 23:59 출차, 마지막 조각 처리)은 코드 위에 주석으로 먼저 적어 둔다

## 연습 문제

- stage3/u01: [pg 92341 주차 요금 계산](https://school.programmers.co.kr/learn/courses/30/lessons/92341) · [pg 60057 문자열 압축](https://school.programmers.co.kr/learn/courses/30/lessons/60057)
- stage2/A/u03: [pg 17682 다트 게임](https://school.programmers.co.kr/learn/courses/30/lessons/17682) · [pg 12930 이상한 문자 만들기](https://school.programmers.co.kr/learn/courses/30/lessons/12930)
- 더 해 보기 (프로그래머스 카카오 기출): [72410 신규 아이디 추천](https://school.programmers.co.kr/learn/courses/30/lessons/72410) · [92334 신고 결과 받기](https://school.programmers.co.kr/learn/courses/30/lessons/92334) · [150370 개인정보 수집 유효기간](https://school.programmers.co.kr/learn/courses/30/lessons/150370) · [64065 튜플](https://school.programmers.co.kr/learn/courses/30/lessons/64065)

## 참고

- [String.split](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/String.html) · [Pattern (정규식 문법 표)](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/regex/Pattern.html) · [StringBuilder](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/StringBuilder.html)
- [Formatter (String.format 형식)](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Formatter.html) · [LocalDate](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/time/LocalDate.html)
