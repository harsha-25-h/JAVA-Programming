package stringProgramms;

public class StringFifteen {
public static void main(String[] args) {
	String s="abbcab";
	for(int i=0;i<s.length();i++) {
		char c=s.charAt(i);
		int freq=0;
		for (int j = 0; j < s.length(); j++) {
			char c2=s.charAt(j);
			if(c==c2) freq++;
		}
		System.out.println(c+" freq is : "+freq);
	}
}
}
