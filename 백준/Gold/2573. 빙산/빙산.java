import java.util.*;
import java.io.*;

class Main
{
	static class Cord{
		int y;
		int x;
		public Cord(int y, int x) {
			this.y=y;
			this.x=x;
		}
	}
	static int[] dx = {1,-1,0,0};
	static int[] dy = {0,0,1,-1};
	static int[][] map;
	static int n,m;
	static boolean split=false;
	
	public static void main(String args[]) throws Exception
	{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        map = new int[n][m];
        
        for(int i=0; i<n; i++) {
        	st = new StringTokenizer(br.readLine());
        	for(int j=0; j<m; j++) {
        		map[i][j] = Integer.parseInt(st.nextToken());
        	}
        }
		
        int year = 0;
        
        
        while(check()) { // 빙산 덩어리 확인
           	// 빙산 높이 줄이기 ( 1년 )
        	int[][] minusMap = new int[n][m];
            for(int i=0; i<n; i++) {
            	for(int j=0; j<m; j++) {
            		if(map[i][j]>0) {
            			int minus = 0;
            			for(int r=0; r<4; r++) {
            				int nx = j+dx[r]; int ny = i+dy[r];
            				if(nx<0 || ny<0 || nx>=m || ny>=n || map[ny][nx]>0) {
            					continue;
            				}
            				minus++;
            			}
            			minusMap[i][j] = minus;
            		}
            	}
            }
            for(int i=0; i<n; i++) {
            	for(int j=0; j<m; j++) {
            		map[i][j]-=minusMap[i][j];
            		map[i][j] = map[i][j]<0?0:map[i][j];
            	}
            }
            year++;
        }
        
        
        // 덩어리가 2개 이상이 되기 전 까지 반복적으로 빙산 높이를 줄여야 함.
        if(split) {
        	System.out.println(year);
        }
        else {
        	System.out.println(0);
        }
	}
	
	static boolean check() { // 분리가 됐는지?
		boolean[][] visited = new boolean[n][m];
		Queue<Cord> que = new LinkedList<>();
		int chunk = 0;
		
		for(int i=0; i<n; i++) {
			for(int j=0; j<m; j++) {
				if(map[i][j]>0 && !visited[i][j]) {
					chunk++;
					que.offer(new Cord(i,j));
					visited[i][j] = true;
					while(!que.isEmpty()) {
						Cord cur = que.poll();
						int cy = cur.y; int cx = cur.x;
						for(int r=0; r<4; r++) {
							int ny = cy+dy[r]; int nx = cx+dx[r];
							if(ny<0 || nx<0 || ny>=n || nx>=m || map[ny][nx]<=0 || visited[ny][nx]) {
								continue;
							}
							que.offer(new Cord(ny,nx));
							visited[ny][nx] = true;
						}
					}
				}
			}
		}
		if(chunk==0) { // 빙산이 다 녹아 없어짐. 분리도 안 됨
			split = false;
			return false;
		}
		else if(chunk>1) { // 분리 됨
			split = true;
			return false;
		}
		return true;
	}
}