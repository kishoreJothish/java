package hell;

public class diamond {

	public static void main(String[] args) {
		int n = 5;
		for (int i = 1; i <= n; i++){           //upperhalf
			for(int j = 1; j<=n-i; j++) {
				System.out.print("");
				
			}
			for(int k = 1; k<=i ; k++) {
				System.out.print("* ");
				
			}
			System.out.println();
		}
		for(int i =n-1; i>=1; i --) {           // lowerhalf
			for(int j = 1; j<=n-i; j++) {
				System.out.print("");
			}
			for (int k = 1; k<=i; k++) {
				System.out.print("* ");
			}
			System.out.println();
		}
		

	}

}
