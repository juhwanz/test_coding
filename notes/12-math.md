# 12 수학 (소수 · 약수 · 최대공약수 · 나머지)

[← 목차](README.md) · 교재 [2단계](https://app.notion.com/p/4236a9dfffa481ea8bfceed193b935e5) 15-A · 연습 `./drill gcd-prime`

## 한눈에

- 소수 하나 판별: **√N까지만** 나눠 본다 → O(√N)
- 범위 안 소수 전부: **에라토스테네스의 체** → O(N log log N)
- 최대공약수: **유클리드 호제법** `gcd(a, b) = gcd(b, a % b)` → O(log N). 최소공배수 = `a / gcd * b`

## 템플릿

```java
// 소수 판별 O(√N)
static boolean isPrime(int n) {
    if (n < 2) return false;                         // 0, 1은 소수 아님
    for (int i = 2; (long) i * i <= n; i++)          // i * i가 넘치지 않게 long
        if (n % i == 0) return false;
    return true;
}

// 에라토스테네스의 체: composite[i] == false 이면 소수
boolean[] composite = new boolean[N + 1];
composite[0] = composite[1] = true;                  // N ≥ 1일 때
for (int i = 2; (long) i * i <= N; i++)
    if (!composite[i])
        for (int j = i * i; j <= N; j += i) composite[j] = true;

// 최대공약수 · 최소공배수
static long gcd(long a, long b) { return b == 0 ? a : gcd(b, a % b); }
static long lcm(long a, long b) { return a / gcd(a, b) * b; }   // 나누기 먼저 (넘침 방지)

// 약수 전부 O(√N)
List<Integer> divs = new ArrayList<>();
for (int i = 1; (long) i * i <= n; i++) {
    if (n % i == 0) {
        divs.add(i);
        if (i != n / i) divs.add(n / i);             // 제곱수일 때 한 번만
    }
}

// 거듭제곱 나머지 O(log e)
static long modPow(long b, long e, long m) {
    long r = 1; b %= m;
    while (e > 0) {
        if ((e & 1) == 1) r = r * b % m;
        b = b * b % m;
        e >>= 1;
    }
    return r;
}
```

## 조합 nCr (나머지로)

| 조건 | 방법 | 복잡도 |
| --- | --- | --- |
| n ≤ 1,000 정도 | 파스칼 삼각형 `C[n][r] = C[n-1][r-1] + C[n-1][r]` | O(n²) |
| n ≤ 100만, MOD가 소수 | 팩토리얼 + 페르마 역원 `a⁻¹ = a^(MOD-2)` | O(n) 준비, O(1) 질문 |
| n ≤ 30, 나머지 없음 | `long`으로 곱하고 나누기를 번갈아 | O(r) |

```java
// 파스칼
long[][] C = new long[N + 1][N + 1];
for (int i = 0; i <= N; i++) {
    C[i][0] = 1;
    for (int j = 1; j <= i; j++) C[i][j] = (C[i - 1][j - 1] + C[i - 1][j]) % MOD;
}

// 팩토리얼 + 역원 (MOD = 1_000_000_007은 소수)
long[] fact = new long[N + 1], inv = new long[N + 1];
fact[0] = 1;
for (int i = 1; i <= N; i++) fact[i] = fact[i - 1] * i % MOD;
inv[N] = modPow(fact[N], MOD - 2, MOD);
for (int i = N; i > 0; i--) inv[i - 1] = inv[i] * i % MOD;
// nCr = fact[n] * inv[r] % MOD * inv[n - r] % MOD   (곱할 때마다 % MOD)
```

- 나머지 없이 작은 n: `long r = 1; for (int i = 1; i <= k; i++) r = r * (n - k + i) / i;` (항상 나눠떨어진다)
- 연습: [boj 11401 이항 계수 3](https://www.acmicpc.net/problem/11401)

## 알아 둘 것

- 나머지 연산: `(a + b) % m = ((a % m) + (b % m)) % m`, 곱하기도 같다. 빼기는 `+ m` 해서 음수 방지
- 약수 개수가 홀수 ⇔ 제곱수
- 큰 수: `long`은 약 9.2 × 10¹⁸. 그 이상은 `java.math.BigInteger`
- 진법 변환: `Integer.toString(n, k)`, `Integer.parseInt(s, k)`
- 자릿수 합: `while (n > 0) { sum += n % 10; n /= 10; }`

## 함정

- `i * i <= n`에서 n이 int 최대 근처면 `i * i`가 넘친다 → `(long) i * i`
- `Math.sqrt`는 실수 오차가 날 수 있다 → 정수 곱으로 비교
- 체는 `i * i`부터 지운다 (그보다 작은 배수는 이미 지워짐)
- lcm은 `a * b / gcd`가 아니라 `a / gcd * b`

## 🔴 내가 틀린 것

- [pg 12977 소수 만들기](../stage1/day1/pg12977/): 2부터 √x까지 나눠 보는 소수 판별 (재풀이 혼자 성공)

## 연습 문제

- stage2/A/u15a: [pg 12940 최대공약수와 최소공배수](https://school.programmers.co.kr/learn/courses/30/lessons/12940) · [pg 12921 소수 찾기](https://school.programmers.co.kr/learn/courses/30/lessons/12921)
- stage2/A/u10: [pg 42839 소수 찾기](https://school.programmers.co.kr/learn/courses/30/lessons/42839) (순열 + 소수)

## 참고

- [cp-algorithms — Binomial coefficients](https://cp-algorithms.com/combinatorics/binomial-coefficients.html) · [Modular inverse](https://cp-algorithms.com/algebra/module-inverse.html)
- [cp-algorithms — Sieve of Eratosthenes](https://cp-algorithms.com/algebra/sieve-of-eratosthenes.html) · [Euclidean algorithm](https://cp-algorithms.com/algebra/euclid-algorithm.html) · [Binary exponentiation](https://cp-algorithms.com/algebra/binary-exp.html)
- [Math](https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/lang/Math.html) (`Math.floorMod`, `Math.addExact`로 넘침 확인 가능)
