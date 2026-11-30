import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
    	HashSet<Integer> hs = new HashSet<>();
    	
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int N = Integer.parseInt(br.readLine());
        for(int i = 0; i<N; i++){
        	hs.add(Integer.parseInt(br.readLine()));
        }

        int[] ar = new int[hs.size()];
		int idx = 0;
        for(int x : hs){
        	ar[idx++] = x;
        }

		Arrays.sort(ar);

		for(int x : ar){
			sb.append(x).append("\n");
		}
		
        System.out.print(sb);
    }
}
