package stringProgramms;

public class StringSeven {
public static void main(String[] args) {
	String s1="Raja123Rani";
	for (int i = 0; i < s1.length(); i++) {
		char c=s1.charAt(i);
		if(c>='0'&&c<='9')
			System.out.println(c);
	}
}
}
