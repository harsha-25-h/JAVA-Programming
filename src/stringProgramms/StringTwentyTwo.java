package stringProgramms;

public class StringTwentyTwo {
public static void main(String[] args) {
	String s="abcde";
	System.out.println(s);
	System.out.println(reverse(s));
}
public static String reverse(String s) {
	String result="";
	for (int i =s.length()-1; i >=0 ; i--) {
		result+=s.charAt(i);
	}
	return result;
}
}
