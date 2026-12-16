import java.util.*;
import java.io.*;

public class Main {
	static class Cord{
		int n;
		int w;
		public Cord(int n, int w) {
			this.n = n;
			this.w = w;
		}
	}
	
	static int n;
	static List<List<Cord>> graph = new ArrayList<>();
	static Queue<Cord> que = new ArrayDeque<>();
	
	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		n = Integer.parseInt(br.readLine());
		for(int i=0; i<=n; i++) {
			graph.add(new ArrayList<>());
		}
		
		for(int i=0; i<n-1; i++) {
			st = new StringTokenizer(br.readLine());
			int s = Integer.parseInt(st.nextToken());
			int e = Integer.parseInt(st.nextToken());
			int w = Integer.parseInt(st.nextToken());
			
			graph.get(s).add(new Cord(e,w));
			graph.get(e).add(new Cord(s,w));
		}
		
		int[] answer = new int[2];
		answer = bfs(1);
		answer = bfs(answer[0]);
		System.out.println(answer[1]);
	}
	
	static int[] bfs(int start) {
		int[] res = new int[2]; // 번호,가중치
		
		que.clear();
		boolean[] visited = new boolean[n+1];
		
		visited[start] = true;
		que.offer(new Cord(start,0));
		
		while(!que.isEmpty()) {
			Cord cur = que.poll();
			int cn = cur.n; int cw = cur.w;
			for(int i=0; i<graph.get(cn).size(); i++) {
				Cord next = graph.get(cn).get(i);
				int nn = next.n; int nw = cw+next.w;
				if(!visited[nn]){
					visited[nn]=true;
					que.offer(new Cord(nn,nw));
					if(res[1]<nw) {
						res[1]=nw;
						res[0] = nn;
					}
				}
				
			}
		}
		return res;
	}
}