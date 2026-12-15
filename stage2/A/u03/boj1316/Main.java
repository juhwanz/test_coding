import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        // 앞에서부터 알파벳 등장 하면 
		int cnt = 0;
        int N = Integer.parseInt(br.readLine());
        for(int k= 0; k<N; k++){
        	int[] alp = new int[26];
        	String str = br.readLine();
        	for(int i = 0; i<str.length(); i++){
        		if(i == 0){
        			alp[str.charAt(i) - 'a']++;
        			continue;
        		}
        		
        		if(str.charAt(i) != str.charAt(i-1)){
        			if(alp[str.charAt(i) - 'a'] > 0){
        				cnt++;
        				break;
        			}
        		}
        		alp[str.charAt(i) - 'a']++;
        	}
        }
        
        System.out.print(N - cnt);
    }
}
