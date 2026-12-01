import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

		PriorityQueue<Integer> min = new PriorityQueue<>();
		
        int N = Integer.parseInt(br.readLine());

        for(int i = 0; i<N; i++){
       		int x = Integer.parseInt(br.readLine());
       		if(x==0 ){
       			if(min.isEmpty()){
       				min.offer(x);
       			}
       			sb.append(min.poll()).append('\n');
       		} 	
       		else{
       			min.offer(x);	
       		}
        }

        System.out.print(sb);
    }
}
