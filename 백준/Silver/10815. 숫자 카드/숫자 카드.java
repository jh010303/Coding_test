import java.util.*;
import java.io.*;

public class Main {
	static int[] card;
	static int[] arr;
	static int n,m;
	
	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		StringBuilder sb = new StringBuilder();
		
		n = Integer.parseInt(br.readLine());
		card = new int[n];
		st = new StringTokenizer(br.readLine());
		for(int i=0; i<n; i++) {
			card[i] = Integer.parseInt(st.nextToken());
		}
		
		
		m = Integer.parseInt(br.readLine());
		arr = new int[m];
		st = new StringTokenizer(br.readLine());
		for(int i=0; i<m; i++) {
			arr[i] = Integer.parseInt(st.nextToken());
		}
		
		Arrays.sort(card);
		
		for(int i=0; i<arr.length; i++) {
			int l=0, r=card.length-1, target = arr[i], flag = 0;
			while(l<=r) {
				int mid = (l+r)/2;
				if(card[mid]>target) {
					r=mid-1;
				}
				else if(card[mid]<target) {
					l=mid+1;
				}
				else {
					flag = 1;
					break;
				}
			}			
			sb.append(flag+" ");
		}
		
		System.out.println(sb);
	}
}