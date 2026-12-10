import java.io.*;
import java.util.*;

class Practice {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st= new StringTokenizer(br.readLine());
        long sum = 0;
        for(int i = 0; i<n; i++){
        	sum += Integer.parseInt(st.nextInt());
        	System.out.println(sum);
        }
    }
}
