import java.io.*;
import java.util.*;

public class Main {
	static int v,e;
	static List<List<Integer>> graph = new ArrayList<>();
	static Queue<Integer> que = new LinkedList<>();
	static int[] colors; // 0 무색, 1 빨, 2 파
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		int testCase = Integer.parseInt(br.readLine());
		
		for(int test = 0; test<testCase; test++) {
			st = new StringTokenizer(br.readLine());
			v = Integer.parseInt(st.nextToken());
			e = Integer.parseInt(st.nextToken());
			
			graph.clear();
			que.clear();
			colors = new int[v+1];
			
			for(int i=0; i<=v; i++) {
				graph.add(new ArrayList<>());
			}
			
			for(int i=0; i<e; i++) {
				st = new StringTokenizer(br.readLine());
				int v1 = Integer.parseInt(st.nextToken());
				int v2 = Integer.parseInt(st.nextToken());
				graph.get(v1).add(v2);
				graph.get(v2).add(v1);
			}
			
			boolean flag = bfs();
			if(flag) {
				System.out.println("YES");
			}
			else {
				System.out.println("NO");
			}
		}
	}
	
	static boolean bfs() {
		boolean flag = true;
		
		for(int j=0; j<colors.length; j++) {
			que.clear();
			if(!flag) {
				break;
			}
			if(colors[j]==0) {
				colors[j]=1;
				que.offer(j);
				while(!que.isEmpty()) {
					if(!flag) {
						break;
					}
					int cn = que.poll(); int ccolor = colors[cn];
					for(int i=0; i<graph.get(cn).size(); i++) {
						int nn = graph.get(cn).get(i); 
						int ncolor = colors[nn];
						
						if(ncolor==0) {
							que.offer(nn);
							colors[nn] = returnColor(ccolor);
						}
						else if(ncolor==ccolor) {
							flag = false;
						}
					}
				}
			}
		}
	
		return flag;
	}
	
	static int returnColor(int color) {
		return color==1?2:1;
	}
}
