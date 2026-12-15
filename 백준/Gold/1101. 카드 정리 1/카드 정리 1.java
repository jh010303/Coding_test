import java.util.*;
import java.io.*;

public class Main {
	static boolean[] visited;
	static int n,m;
	static int[][] arr;
	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		n = Integer.parseInt(st.nextToken());
		m = Integer.parseInt(st.nextToken());
		
		arr = new int[n][m];
		visited = new boolean[m];
		
		for(int i=0; i<n; i++) {
			st = new StringTokenizer(br.readLine());
			for(int j=0; j<m; j++) {
				arr[i][j] = Integer.parseInt(st.nextToken());
			}
		}
		
		int excep = 0;
		int empty = 0;
		for(int i=0; i<n; i++) {
			int cnt = 0;
			int last = -1;
			for(int j=0; j<m; j++) {
				if(arr[i][j]>0) {
					cnt++;
					last = j;
				}
			}
			if(cnt==1 && !visited[last]) {
				visited[last]=true;
				excep++;
			}
			else if(cnt==0) {
				empty++;
			}
		}
		
		System.out.println(n-excep-empty-1<0?0:n-excep-empty-1);	
	}
}

// 1개의 색만 이가지고 있는 다른 상자와 색이 겹치지 않고 1개의 색만 가지고 있는 상자의 최대 개수
