import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

		long n = Long.parseLong(br.readLine());

		// 코드1 수행 횟수: (n-1) + (n-2) + ... + 1 = n(n-1)/2
		// n = 500,000이면 약 1,250억이라 int에 안 들어간다 → long
		long cnt = n * (n - 1) / 2;

        sb.append(cnt).append("\n");
        sb.append(2).append("\n"); // n²에 비례 → 최고차항 차수 2

        System.out.print(sb);
    }
}
