package string;
import java.util.*;

public class vowel_to_dollar {

	public static void main(String[] args) { //without inbuilt function
		String s = "Hello";
		String result = "";
		for(int i = 0; i<s.length(); i++) {
			char ch = s.charAt(i);
			if (ch =='a' || ch == 'e'|| ch == 'i'|| ch=='o'|| ch == 'u') {
				result = result+"$";
				
			}else {
				result = result+ch;
			}
			System.out.print(result);
		}
		
	}

}

//String s = "Hello";                                  // using built in functions
//String result = s.replaceAll("[aeiouAEIOU]","$");
//System.out.println(result);













