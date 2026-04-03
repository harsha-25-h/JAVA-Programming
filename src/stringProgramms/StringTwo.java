package stringProgramms;

public class StringTwo {
public static void main(String[] args) {
	String s1=new String();
	s1="java";
	System.out.println(s1);
	String s2=new String();
	s2="programs";
	System.out.println(s2);
	System.out.println(s1==s2);
	System.out.println(s1.equals(s2));
	String s3=new String();
	s3="java";
	System.out.println(s3);
	System.out.println(s1==s3);
	System.out.println(s1.equals(s3));
}
}
