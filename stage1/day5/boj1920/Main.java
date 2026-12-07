import java.io.*;
import java.util.*;

public class Main {
	static int N,M;
	static int[] A;
	static int[] target;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

		N = Integer.parseInt(br.readLine());
		A = new int[N];

		StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i<N; i++){
        	A[i] = Integer.parseInt(st.nextToken());
        }

        M = Integer.parseInt(br.readLine());
        target = new int[M];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i<M;i++){
        	target[i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(A);
        for(int x : target){
        	int lo = 0;
         	int hi = A.length;
        	while(lo<hi){
        		int mid = lo +(hi - lo) / 2;
        		// 가운데 값이 타겟 이상.
        		if(A[mid] >= x){
        			hi = mid;
        		}
        		// 가운데 값이 타겟 미만.
        		else{
        			lo = mid + 1;
        		}
        	}
        	// lo == N이면 x가 모든 값보다 큼 → 없음 (A[lo]를 보기 전에 먼저 검사)
        	sb.append(lo < N && A[lo] == x ? 1 : 0).append("\n");
        }

        System.out.print(sb);
    }
}
