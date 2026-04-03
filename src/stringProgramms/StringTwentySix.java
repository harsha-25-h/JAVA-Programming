package stringProgramms;

public class StringTwentySix {
public static void main(String[] args) {
	String s="abc";
	for (int i = 0; i < s.length(); i++) {
		String result="";
		for (int j = i; j < s.length(); j++) {
			result+=s.charAt(j);
			System.out.println(result);
		}
	}
}
}
