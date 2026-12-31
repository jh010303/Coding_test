import java.util.*;
import java.io.*;

public class Main {
	static long[] dp;
	static int n;
	
	public static void main(String[] args) throws Exception{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		StringTokenizer st;
		n = Integer.parseInt(br.readLine());
		
		dp = new long[n+2];
		dp[1] = 1; dp[2] = 1;
		
		System.out.println(fib(n));
		
	}
	
	static long fib(int n) {
		if(n<=0) {
			return 0;
		}
		if(dp[n]!=0) {
			return dp[n];
		}
		
		return dp[n] = fib(n-1)+fib(n-2);
	}
}