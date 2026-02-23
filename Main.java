import java.util.Scanner;

public class Main {
	static final int N = 1009;
	static int[] f = new int [N];
	static int[] a = new int [N];
	static int n;
	
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		
		n = sc.nextInt();
		for(int i = 1;i<=n;i++) {
			a[i]=sc.nextInt();
			f[i]=1;
			for(int j = 1;j<i;j++) {
				if(a[j]<a[i]) {
					f[i]=Math.max(f[i], f[j]+1);
				}
			}
		}
		int ans = 0;
		for(int i = 1;i<=n;i++) {
			ans=Math.max(ans, f[i]);
		}
		System.out.print(ans);
		sc.close();
	}
}