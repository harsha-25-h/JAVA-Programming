package stringProgramms;

public class StringEighteen {
public static void main(String[] args) {
	String s="java";
	System.out.println(s);
	char oldchar='a';
	char newchar='$';
	System.out.println(replace(s, oldchar, newchar));
	}
	public static String replace(String s,char oldchar ,char  newchar) {
		String result="";
		for (int i = 0; i < s.length(); i++) {
			if(s.charAt(i)==oldchar) {
			result+=newchar;
			}else {
			result+=s.charAt(i);
			}
		}
		return result;
	}
}
