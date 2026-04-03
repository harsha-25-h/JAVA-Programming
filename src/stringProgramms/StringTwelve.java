package stringProgramms;

public class StringTwelve {
public static void main(String[] args) {
	String s="programming";
    s=s.toUpperCase();
   for (int i = 0; i < s.length(); i++) {
	char c= s.charAt(i);
	switch(c) {
	case 'A':
	case 'E':
	case 'I':
	case 'O':
	case 'U':System.out.println(c);
	}
}
}
}
