import java.io.*;
import java.util.*;

public class Main {
	static int N, M;
	static int[] nums;
	static int min = Integer.MAX_VALUE;
	static int total;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		nums = new int[N];

		st = new StringTokenizer(br.readLine());
		for(int i = 0; i<N; i++){
			nums[i] = Integer.parseInt(st.nextToken());
		}
		
    	comb(0, 0, 0);

        System.out.print(total);
    }
    static void comb(int start, int depth, int sum){
    	if(depth == 3){
    		if(min > Math.abs(M - sum) && sum <= M){
    			min = Math.abs(M - sum);
    			total = sum;
    		}
    		return;
    	}
    	for(int i = start; i< N; i++){
    		comb(i+1, depth+1, sum+nums[i]);
    	}
    }
}
