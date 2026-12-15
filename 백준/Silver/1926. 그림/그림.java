import java.io.*;
import java.util.*;

public class Main {	
	static class Cord{
		int y;
		int x;
		public Cord(int y, int x) {
			this.y = y;
			this.x = x;
		}
	}
	static int[] dx = {1,-1,0,0};
	static int[] dy = {0,0,1,-1};
	static int[][] arr;
	static boolean[][] visited;
	static int n,m,cnt,area;
	static Queue<Cord> que = new ArrayDeque<>();
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		st = new StringTokenizer(br.readLine());
		n = Integer.parseInt(st.nextToken());
		m = Integer.parseInt(st.nextToken());
		
		arr = new int[n][m];
		visited = new boolean[n][m];
		
		for(int i=0; i<n; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j=0; j<m; j++) {
				arr[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		for(int i=0; i<n; i++) {
			for(int j=0; j<m; j++) {
				if(!visited[i][j] && arr[i][j]==1) {
					cnt++;
					area = Math.max(area, bfs(i,j));
				}
			}
		}
		
		System.out.println(cnt);
		System.out.println(area);
		
	}	
	
	static int bfs(int y, int x) {
		que.clear();
		visited[y][x] = true;
		que.offer(new Cord(y,x));
		int tempArea = 1;
		
		while(!que.isEmpty()) {
			Cord cur = que.poll();
			int cy = cur.y; int cx = cur.x;
			for(int i=0; i<4; i++) {
				int ny = cy+dy[i]; int nx = cx+dx[i];
				if(ny<0 || nx<0 || ny>=n || nx>=m || visited[ny][nx] || arr[ny][nx]!=1) {
					continue;
				}
				visited[ny][nx]=true;
				que.offer(new Cord(ny,nx));
				tempArea++;
			}
		}
		
		return tempArea;
	}
}
