import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

		StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

		int[] S = new int[N];
		st = new StringTokenizer(br.readLine());
        for(int i = 0; i< N; i++){
        	if(i ==0){
        		S[i] = Integer.parseInt(st.nextToken());
        	}
        	else{
        		S[i] = S[i-1] + Integer.parseInt(st.nextToken());
        	}
        }
		int max = Integer.MIN_VALUE;
        for(int i = K-1 ; i<N; i++){
        	if(i == K-1){
        		max = Math.max(S[i], max);
        	}
        	else{
        		max = Math.max(S[i] - S[i-K], max);	
        	}
        }

        System.out.print(max);
    }
}
