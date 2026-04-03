package stringProgramms;

public class StringTwentyEight {
public static void main(String[] args) {
	String s1="javaProgram";
	String s2="javaProgram";
	System.out.println(s1==s2);
	StringBuffer sb1= new StringBuffer(s1);
	StringBuffer sb2= new StringBuffer(s1);
	System.out.println(sb1==sb2);
	System.out.println(sb1.equals(sb2));
}
}