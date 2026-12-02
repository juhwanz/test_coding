import java.io.*;
import java.util.*;

public class Main {
	static class Node{
		int x,y;
		public Node(int x, int y){
			this.x = x;
			this.y = y;
		}
	}
	static int[] dx = {-1,1,0,0};
	static int[] dy = {0,0,-1,1};
	static boolean[][] visited;
	static int N, M;
	static int[][] board;
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
		StringTokenizer st = new StringTokenizer(br.readLine());
		N = Integer.parseInt(st.nextToken());
		M = Integer.parseInt(st.nextToken());

		board = new int[N][M];
		visited = new boolean[N][M];

		for(int i = 0; i< N; i++){
			String str = br.readLine();
			for(int j = 0; j< M; j++){
				board[i][j] = Integer.parseInt(str.substring(j,j+1));
			}
		}

		bfs(0,0);
		
        System.out.print(board[N-1][M-1]);
    }
    static void bfs(int x, int y){
    	Queue<Node> q = new ArrayDeque<>();
    	q.offer(new Node(x,y));
    	visited[x][y] = true;

    	while(!q.isEmpty()){
    		Node now = q.poll();
    		for(int i = 0; i<4; i++){
    			int nx = now.x + dx[i];
    			int ny = now.y + dy[i];
    			if(nx >= 0 && ny >=0 && nx < N && ny < M && board[nx][ny] == 1){
    				if(!visited[nx][ny]){
    					board[nx][ny] = board[now.x][now.y] + 1;
    					visited[nx][ny] = true;
    					q.offer(new Node(nx,ny));
    				}
    			}
    		}
    	}

    	
    }
}
