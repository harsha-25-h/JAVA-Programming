package stringProgramms;

public class StringTen {
public static void main(String[] args) {
	String s="ABCDE";
	System.out.println(s);
	System.out.println(ToLowerCase(s));
}
public static String ToLowerCase(String s) {
	String res="";
	for(int i=0;i<s.length();i++) {
		char c=s.charAt(i);
		if(c>='A'&&c<='Z') {
			c+=32;
			res=res+c;
		}
		else {
			res=res+c;
		}
	}
	return res;
}
}
