package stringProgramms;

public class StringNine {
public static void main(String[] args) {
	String s="Abcde";
	System.out.println(s);
	System.out.println(ToUpperCase(s));
}
public static String ToUpperCase(String s) {
	String res="";
	for(int i=0;i<s.length();i++) {
		char c=s.charAt(i);
		if(c>='a'&&c<='z') {
			c-=32;
			res+=c;
		}
		else {
			res+=c;
		}
	}
	return res;
}
}
