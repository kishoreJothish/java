package digit_extraction;

public class factorial_sum {

	public static void main(String[] args) {
		int n = 234;
		int sum=0;
		int rem;
		
		while(n>0) {
			rem=n%10;
			int fact=1;
			
		for(int i=1;i<=rem;i++) {
			fact = fact*i;
		}
		sum=sum+fact;
		n=n/10;
		}
		System.out.println(sum);
		
	}

}