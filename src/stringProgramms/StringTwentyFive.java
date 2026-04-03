package stringProgramms;

public class StringTwentyFive {
public static void main(String[] args) {
	String s="{[]()}{]";
	while(true) {
		if(s.length()%2!=0) {
			System.out.println("Un-Balenced");
			break;
		}
		s=s.replace("{}", "");
		s=s.replace("[]", "");
		s=s.replace("()", "");
		if(s.length()==0) {
			System.out.println("Balence");
			break;
		}else {
			System.out.println("Un-Balenced");
			break;
		}
	}
		}
}
