package stringProgramms;
public class StringFive {
public static void main(String[] args) {
	String s1="java";
	String s2=" programs";
	s1="core"+s1;
	String s3="java programs";
	s2="java"+s2;
	System.out.println(s2==s3);
	System.out.println(s2.equals(s3));
	s3=s3+"";
	s1=s3;
	System.out.println(s1==s2);
	System.out.println(s1.equals(s3));
	System.out.println(s1==s3);
}
}
