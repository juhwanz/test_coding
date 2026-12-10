import java.io.*;
import java.util.*;

public class Main {
	static int N,M;
	static int[] picked;
	static int[] ar;
	static boolean[] visited;
	static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());


		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		ar = new int[N];
		picked = new int[M];
		visited = new boolean[N];

		for(int i = 0; i <N; i++){
			ar[i] = i+1;
		}

		perm(0);

        System.out.print(sb);
    }
    static void perm(int depth){
    	if(depth == M){
			for(int i = 0; i< M; i++){
				sb.append(picked[i]).append(" ");
			}
			sb.append("\n");
    		return;
    	}
    	for(int i = 0; i < N; i++){
    		if(!visited[i]){
    			visited[i] = true;
    			picked[depth] = ar[i];
    			perm(depth+1);
    			visited[i] = false;
    		}
    	}
    }
}
