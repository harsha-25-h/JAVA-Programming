package stringProgramms;

public class StringTwentyOne {
public static void main(String[] args) {
	String s="abcde";
	System.out.println(s);
	int userinput=2;
	String result="";
	for (int i =s.length()-userinput; i <s.length(); i++) {
		result+=s.charAt(i);
	}
	for (int j = 0; j < s.length()-userinput; j++) {
		result+=s.charAt(j);
	}
	System.out.println(result);
}
}
