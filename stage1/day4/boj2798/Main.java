import java.io.*;
import java.util.*;

public class Main {
	static int min = Integer.MAX_VALUE;
	static int sol = 0;
	static int N, M = 0;
	static int[] card;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		card = new int[N];
		st = new StringTokenizer(br.readLine());
		for(int i = 0; i< N ; i++){
			card[i] = Integer.parseInt(st.nextToken());
		}

		comb(0,0,0);

		
        System.out.print(sol);
    }
    static void comb(int start, int depth, int sum){
    	if(depth == 3){
    		if( Math.abs(M - sum) < min && sum <= M){
    			min = Math.abs(M-sum);
    			sol = sum;
    		}
    		return;
    	}
    	for(int i = start; i< N; i++){
    		comb(i+1, depth+1, sum + card[i]); 
    	}
    }
}
