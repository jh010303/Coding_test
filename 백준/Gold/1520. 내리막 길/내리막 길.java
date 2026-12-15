import java.util.*;
import java.io.*;

public class Main {
	static int[] dx = {1,-1,0,0};
	static int[] dy = {0,0,1,-1};
	static int n,m;
	static int[][] arr,dp;
	
	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		m = Integer.parseInt(st.nextToken());
		n = Integer.parseInt(st.nextToken());
		
		arr = new int[m][n];
		dp = new int[m][n];
		
		for(int i=0; i<m; i++) {
			Arrays.fill(dp[i], -1);
		}
		for(int i=0; i<m; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j=0; j<n; j++) {
				arr[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		System.out.println(backTracking(0,0,arr[0][0]));
	}
	
	static int backTracking(int y, int x, int bef){
		if(y==m-1 && x==n-1) {
			return 1;
		}
		
		if(dp[y][x]!=-1) {
			return dp[y][x];
		}
		
		int temp = 0;
		for(int i=0; i<4; i++) {
			int ny = y+dy[i];
			int nx = x+dx[i];
			if(ny<0 || nx<0 || ny>=m || nx>=n || arr[ny][nx]>=bef) {
				continue;
			}
			temp+=backTracking(ny,nx,arr[ny][nx]);
		}
		
		dp[y][x] = temp;
		return dp[y][x];
	}
}
