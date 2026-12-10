import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

		StringTokenizer st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());

        int[] nums = new int[N];
        int[] S = new int[N];

		st = new StringTokenizer(br.readLine());
		for(int i = 0; i<nums.length; i++){
			nums[i] = Integer.parseInt(st.nextToken());
			if(i == 0){
				S[i] = nums[i];
			}
			else{
				S[i] = S[i-1] + nums[i];
			}
		}
	
		for(int i = 0; i< M; i++){
			st = new StringTokenizer(br.readLine());
			int a = Integer.parseInt(st.nextToken()) - 1;
			int b = Integer.parseInt(st.nextToken()) - 1;
			if(a==0){
				sb.append(S[b]).append("\n");
			}
			else{
				sb.append(S[b] - S[a-1]).append("\n");
			}
		}
        System.out.print(sb);
    }
}
