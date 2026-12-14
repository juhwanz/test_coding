# 17 SQL (프로그래머스 · MySQL 기준)

[← 목차](README.md) · 교재 [1단계](https://app.notion.com/p/4236a9dfffa481fe9114e38b688ab718) SQL · [2단계](https://app.notion.com/p/4236a9dfffa481ea8bfceed193b935e5) 19 · [3단계](https://app.notion.com/p/4236a9dfffa481a08827f029a4471207) 09

## 한눈에

- 실행 순서: **FROM → JOIN → WHERE → GROUP BY → HAVING → SELECT → ORDER BY → LIMIT**
- 그래서 `WHERE`에서는 SELECT 별칭·집계 함수를 못 쓴다. 집계 조건은 `HAVING`
- `NULL`은 `=`로 비교 못 한다 → `IS NULL` / `IS NOT NULL`

## 기본 모양

```sql
SELECT   COL_A, COUNT(*) AS CNT, SUM(PRICE) AS TOTAL
FROM     T
WHERE    STATUS = 'DONE'                 -- 행 거르기 (집계 전)
GROUP BY COL_A
HAVING   COUNT(*) >= 2                   -- 그룹 거르기 (집계 후)
ORDER BY TOTAL DESC, COL_A ASC
LIMIT    10;
```

## JOIN

```sql
-- 양쪽 모두 있는 것
SELECT A.ID, B.NAME
FROM A
JOIN B ON A.B_ID = B.ID;

-- A에는 있는데 B에는 없는 것 (없어진 기록 찾기)
SELECT A.ID
FROM A
LEFT JOIN B ON A.ID = B.ID
WHERE B.ID IS NULL;
```

## 자주 쓰는 함수

| 하고 싶은 것 | MySQL |
| --- | --- |
| 개수 / 합 / 평균 / 최대 | `COUNT(*)` · `SUM` · `AVG` · `MAX` · `MIN` (`COUNT(col)`은 NULL 제외) |
| 반올림 · 버림 | `ROUND(x, 2)` · `TRUNCATE(x, 0)` · `FLOOR` · `CEIL` |
| NULL 대체 | `IFNULL(col, 'No')` · `COALESCE(a, b, c)` |
| 조건 분기 | `CASE WHEN x >= 10 THEN 'A' ELSE 'B' END` · `IF(cond, a, b)` |
| 날짜 형식 | `DATE_FORMAT(d, '%Y-%m-%d')` |
| 연·월·시 | `YEAR(d)` · `MONTH(d)` · `HOUR(d)` |
| 날짜 차이 | `DATEDIFF(끝, 시작)` (일 수, 대여 기간이면 `+ 1`) |
| 기간 조건 | `d BETWEEN '2022-10-01' AND '2022-10-31'` (DATETIME이면 끝 날짜 시간 주의) |
| 문자열 | `CONCAT(a, b)` · `SUBSTRING(s, 1, 3)` · `LIKE '%서울%'` · `LEFT(s, 2)` |
| 중복 제거 | `SELECT DISTINCT` · `COUNT(DISTINCT col)` |

## 그룹에서 최댓값 행 찾기

```sql
-- 분류별 가장 비싼 식품
SELECT CATEGORY, PRICE, PRODUCT_NAME
FROM FOOD_PRODUCT
WHERE (CATEGORY, PRICE) IN (
    SELECT CATEGORY, MAX(PRICE) FROM FOOD_PRODUCT GROUP BY CATEGORY
);

-- 윈도우 함수 버전 (MySQL 8)
SELECT * FROM (
    SELECT *, RANK() OVER (PARTITION BY CATEGORY ORDER BY PRICE DESC) AS RK
    FROM FOOD_PRODUCT
) X
WHERE RK = 1;
```

## 빈 시간대까지 0으로 (입양 시각 구하기 2)

```sql
WITH RECURSIVE H AS (
    SELECT 0 AS HOUR
    UNION ALL
    SELECT HOUR + 1 FROM H WHERE HOUR < 23
)
SELECT H.HOUR, COUNT(O.ANIMAL_ID) AS COUNT
FROM H
LEFT JOIN ANIMAL_OUTS O ON HOUR(O.DATETIME) = H.HOUR
GROUP BY H.HOUR
ORDER BY H.HOUR;
```

## 함정

- `GROUP BY`에 없는 열을 SELECT하면 아무 행의 값이 나온다 (위의 "최댓값 행" 방법으로)
- `COUNT(*)` vs `COUNT(col)`: LEFT JOIN 뒤에 0을 세려면 **오른쪽 테이블의 열**을 센다
- 날짜 출력 형식이 예시와 다르면 오답 → `DATE_FORMAT`
- 정렬 조건이 두 개인지 문제 끝까지 읽기
- 문자열 비교는 작은따옴표 `'...'`

## 연습 문제

- 1단계: [sql 59034 모든 레코드 조회하기](../stage1/sql/sql59034/) · [sql 59040 고양이와 개는 몇 마리](../stage1/sql/sql59040/) · [sql 133026 성분으로 구분한 아이스크림 총 주문량](../stage1/sql/sql133026/)
- stage2/A/u19: [59042 없어진 기록 찾기](https://school.programmers.co.kr/learn/courses/30/lessons/59042) · [131123 즐겨찾기가 가장 많은 식당](https://school.programmers.co.kr/learn/courses/30/lessons/131123) · [131117 5월 식품들의 총매출](https://school.programmers.co.kr/learn/courses/30/lessons/131117)
- stage3/u09: [157340 대여중/대여 가능 구분](https://school.programmers.co.kr/learn/courses/30/lessons/157340) · [164668 총 거래금액](https://school.programmers.co.kr/learn/courses/30/lessons/164668) · [131116 분류별 가장 비싼 식품](https://school.programmers.co.kr/learn/courses/30/lessons/131116) · [131532 년, 월, 성별 별 회원 수](https://school.programmers.co.kr/learn/courses/30/lessons/131532) · [59413 입양 시각 구하기(2)](https://school.programmers.co.kr/learn/courses/30/lessons/59413)

## 참고

- MySQL 8.0 공식 문서: [SELECT](https://dev.mysql.com/doc/refman/8.0/en/select.html) · [JOIN](https://dev.mysql.com/doc/refman/8.0/en/join.html) · [집계 함수](https://dev.mysql.com/doc/refman/8.0/en/aggregate-functions.html) · [날짜 함수](https://dev.mysql.com/doc/refman/8.0/en/date-and-time-functions.html) · [CASE·IF·IFNULL](https://dev.mysql.com/doc/refman/8.0/en/flow-control-functions.html) · [WITH (재귀 CTE)](https://dev.mysql.com/doc/refman/8.0/en/with.html) · [윈도우 함수](https://dev.mysql.com/doc/refman/8.0/en/window-functions-usage.html)
