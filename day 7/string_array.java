package string;

public class string_array {

	public static void main(String[] args) {
		String s = "Java, python, SQL";
		String arr[] = s.split(",");
		for(int i = 0; i<arr.length; i++) {
			System.out.println(arr[i]);
			
		}

	}

}
