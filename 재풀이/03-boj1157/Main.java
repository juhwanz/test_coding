import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        String str = br.readLine().toLowerCase();
		int[] ar = new int[26];
        for(int i = 0; i<str.length();i++){
        	ar[str.charAt(i) - 'a']++;
        }

		int max =0;
        for(int x : ar){
        	max = Math.max(max, x);
        }

		int cnt = 0;
        for(int i = 0; i<ar.length; i++){
        	if(ar[i] == max){
        		sb.append((char) (i + 'A'));
        		cnt++;
        	}
        }

		if(cnt > 1){
			System.out.print('?');
		}
		else{
			System.out.print(sb);
		}
    }
}
