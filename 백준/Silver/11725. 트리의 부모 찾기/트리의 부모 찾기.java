import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.StringTokenizer;

public class Main {
	static List<List<Integer>> graph = new ArrayList<>();
	static int n;
	static Queue<Integer> que = new LinkedList<>();
	static boolean[] visited;
	static int[] answer;
	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		n = Integer.parseInt(br.readLine());
		visited = new boolean[n+1];
		answer = new int[n+1];
		
		for(int i=0; i<=n; i++) {
			graph.add(new ArrayList<>());
		}
		
		for(int i=1; i<n; i++) {
			st = new StringTokenizer(br.readLine());
			int v1 = Integer.parseInt(st.nextToken());
			int v2= Integer.parseInt(st.nextToken());
			
			graph.get(v1).add(v2);
			graph.get(v2).add(v1);
		}
		
		que.offer(1);
		visited[1] = true;
		while(!que.isEmpty()) {
			int cur = que.poll();
			for(int i=0; i<graph.get(cur).size(); i++) {
				int next = graph.get(cur).get(i);
				if(visited[next]) {
					continue;
				}
				answer[next] = cur;
				que.offer(next);
				visited[next] = true;
			}
		}
		
		for(int i=2; i<answer.length; i++) {
			System.out.println(answer[i]);
		}
	}
}
