package stringProgramms;

public class StringTwentyThree {
	public static void main(String[] args) {
		String s="MaLaYalam";
		System.out.println(s);
		s=s.toUpperCase();
		if(s.equals(reverse(s)))
		System.out.println("palindrome");
		else
			System.out.println("not palindrome");
	}
	public static String reverse(String s) {
		String result="";
		for (int i =s.length()-1; i >=0 ; i--) {
			result+=s.charAt(i);
		}
		return result;
	}
}
