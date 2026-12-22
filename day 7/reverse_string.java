package string;

public class reverse_string {

	public static void main(String[] args) {
		String s = "kishore";
		String rev = "";
		for (int i=s.length()-1; i>=0 ; i--) {
			rev = rev+s.charAt(i);
			System.out.print("reverse:" + rev);
			
		}

	}

}
