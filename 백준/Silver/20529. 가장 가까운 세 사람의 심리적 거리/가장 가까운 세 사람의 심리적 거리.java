import java.util.*;
import java.io.*;

public class Main {
	static int n, answer;
	static List<String> arr = new ArrayList<>();
	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		
		int testCase = Integer.parseInt(br.readLine());
		for(int test=0; test<testCase; test++) {
			n = Integer.parseInt(br.readLine());
			st = new StringTokenizer(br.readLine());
			answer = Integer.MAX_VALUE;
			arr.clear();
			for(int i=0; i<n; i++) {
				String temp = st.nextToken();
				arr.add(temp);
			}		
			if(n>32) {
				answer=0;
			}
			else {
				combine(-1,new ArrayList<>(),0);
			}
			System.out.println(answer);
		}
	}
	
	static void combine(int bef, List<String> temp, int cnt) {
		if(cnt==3) {
			int res = 0;
			for(int i=0; i<2; i++) {
				for(int j=i+1; j<3; j++) {
					res+=distance(temp.get(i),temp.get(j));
				}
			}
			answer = Math.min(answer, res);
			return;
		}
		
		for(int i=bef+1; i<n; i++) {
			temp.add(arr.get(i));
			combine(i,temp,cnt+1);
			temp.remove(cnt);
		}
	}
	
	static int distance(String a, String b) {
		int res = 0;
		for(int i=0; i<4; i++) {
			if(a.charAt(i)!=b.charAt(i)){
				res++;
			}
		}
		
		return res;
	}
}