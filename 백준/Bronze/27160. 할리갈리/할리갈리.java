import java.io.*;
import java.util.*;

public class Main {	
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		HashMap<String,Integer> mp = new HashMap<>();
		
		int n = Integer.parseInt(br.readLine());
		for(int i=0; i<n; i++) {
			st = new StringTokenizer(br.readLine());
			String s = st.nextToken();
			int cnt = Integer.parseInt(st.nextToken());
			if(!mp.containsKey(s)) {
				mp.put(s, cnt);
			}
			else {
				mp.put(s, mp.get(s)+cnt);
			}
		}
		
		boolean flag = false;
		for(String k:mp.keySet()) {
			if(mp.get(k)==5) {
				flag = true;
				break;
			}
		}
		if(flag) {
			System.out.println("YES");
		}
		else {
			System.out.println("NO");
		}
	}	
}
