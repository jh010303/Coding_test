import java.util.*;
import java.io.*;

public class Main {
	static int[] dx = {1,-1,0,0};
	static int[] dy = {0,0,1,-1};
	static int n,m,answer=Integer.MAX_VALUE;
	static char[][] arr;
	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st = new StringTokenizer(br.readLine());
		
		n = Integer.parseInt(st.nextToken());
		m = Integer.parseInt(st.nextToken());
		
		arr = new char[n][m];
		
		for(int i=0; i<n; i++) {
			String s = br.readLine();
			for(int j=0; j<m; j++) {
				arr[i][j] = s.charAt(j);
			}
		}
		
		for(int p=0; p<=n-8; p++) {
			for(int q=0; q<=m-8; q++) {
				int tempCntW = 0;
				int tempCntB = 0;
				for(int i=p; i<p+8; i++) {
					for(int j=q; j<q+8; j++) {
						if(((i-p)%2==0 && (j-q)%2==0) || ((i-p)%2==1 && (j-q)%2==1)) {
							if(arr[i][j]!='W') {
								tempCntW++;
							}
							else {
								tempCntB++;
							}
						}
						else {
							if(arr[i][j]!='B') {
								tempCntW++;
							}else {
								tempCntB++;
							}
						}	
					}
				}
				answer = Math.min(answer, Math.min(tempCntW, tempCntB));
			}
		}
		
		System.out.println(answer);
	}
}
