package digit_extraction;

public class amstrong {

	public static void main(String[] args) {
		int n =153;
		int temp = n;
		int sum = 0;
		while (n>0) {
			int digit = n%10;
			sum = sum + digit * digit;
			n = n/10;
		}
		if (temp == sum) {
			System.out.println("Amstrong");
		}
		else {
			System.out.println("Not Amstrong");
		}
	}

}
