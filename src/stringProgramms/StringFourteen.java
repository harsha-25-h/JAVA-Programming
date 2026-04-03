package stringProgramms;

public class StringFourteen {
	public static void main(String[] args) {
		String s="@$programming123";
		System.out.println(s);
	    s=s.toUpperCase();
	    int vowels=0;
	    int consonent=0;
	    for (int i = 0; i < s.length(); i++) {
		char c= s.charAt(i);
		if(c>='A'&&c<='Z') {
		switch(c) {
		case 'A':
		case 'E':
		case 'I':
		case 'O':
		case 'U':vowels++; break;
		default :consonent++;
		}
		}
	}System.out.println("vowels : "+vowels); System.out.println("consonents : "+consonent);
	}
}
