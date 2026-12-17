package digit_extraction;
import java.util.Scanner;
public class Sumof_odd_even {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int n = sc.nextInt();
		int sum=0;
		int summ=0;
		for(int i=0;i<=n;i++) {
			if(i%2==0) {
				summ=summ+i;
			}else {
				sum=sum+i;
			}
		}
			
			System.out.println("ODD SUM ");
			System.out.println(sum);
			System.out.println("EVEN SUM ");
			System.out.println(summ);

	}

}