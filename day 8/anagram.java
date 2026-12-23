package string;
import java.util.*;
public class anagram {
	public static void main(String[] args) {
		String s1 = "listenig";
		String s2 = "silent";
		char a[] = s1.toCharArray();
		char b[] = s1.toCharArray();
		Arrays.sort(a);
		Arrays.sort(b);
		Arrays.equals(a,b);
		if(Arrays.equals(a,b)) {
			System.out.println("Anagram");
		
		}else {
			System.out.println("not Anagram");
		}
	}

}
